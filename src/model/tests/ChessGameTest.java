package model.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Bishop;
import model.ChessGame;
import model.King;
import model.Knight;
import model.Move;
import model.Pawn;
import model.Piece;
import model.Queen;
import model.Rook;

import static org.junit.jupiter.api.Assertions.*;

public class ChessGameTest {

	private ChessGame game;

	@BeforeEach
	void setup() {
		game = new ChessGame();
	}

	@Test
	void testInitialBoardSetup() {
		// Schwarze Bauern (Reihe 1)
		for (int col = 0; col < 8; col++) {
			Piece p = game.getPiece(1, col);
			assertNotNull(p, "Schwarzer Bauer in Reihe 1, Spalte " + col + " sollte nicht null sein");
			assertTrue(p instanceof Pawn && !p.isWhite(), "Erwartet: schwarzer Bauer auf (1," + col + ")");
		}

		// Weiße Bauern (Reihe 6)
		for (int col = 0; col < 8; col++) {
			Piece p = game.getPiece(6, col);
			assertNotNull(p, "Weißer Bauer in Reihe 6, Spalte " + col + " sollte nicht null sein");
			assertTrue(p instanceof Pawn && p.isWhite(), "Erwartet: weißer Bauer auf (6," + col + ")");
		}

		// Türme
		assertTrue(game.getPiece(0, 0) instanceof Rook && !game.getPiece(0, 0).isWhite(), "Schwarzer Turm auf a8");
		assertTrue(game.getPiece(0, 7) instanceof Rook && !game.getPiece(0, 7).isWhite(), "Schwarzer Turm auf h8");
		assertTrue(game.getPiece(7, 0) instanceof Rook && game.getPiece(7, 0).isWhite(), "Weißer Turm auf a1");
		assertTrue(game.getPiece(7, 7) instanceof Rook && game.getPiece(7, 7).isWhite(), "Weißer Turm auf h1");

		// Springer
		assertTrue(game.getPiece(0, 1) instanceof Knight && !game.getPiece(0, 1).isWhite(),
				"Schwarzer Springer auf b8");
		assertTrue(game.getPiece(0, 6) instanceof Knight && !game.getPiece(0, 6).isWhite(),
				"Schwarzer Springer auf g8");
		assertTrue(game.getPiece(7, 1) instanceof Knight && game.getPiece(7, 1).isWhite(), "Weißer Springer auf b1");
		assertTrue(game.getPiece(7, 6) instanceof Knight && game.getPiece(7, 6).isWhite(), "Weißer Springer auf g1");

		// Läufer
		assertTrue(game.getPiece(0, 2) instanceof Bishop && !game.getPiece(0, 2).isWhite(), "Schwarzer Läufer auf c8");
		assertTrue(game.getPiece(0, 5) instanceof Bishop && !game.getPiece(0, 5).isWhite(), "Schwarzer Läufer auf f8");
		assertTrue(game.getPiece(7, 2) instanceof Bishop && game.getPiece(7, 2).isWhite(), "Weißer Läufer auf c1");
		assertTrue(game.getPiece(7, 5) instanceof Bishop && game.getPiece(7, 5).isWhite(), "Weißer Läufer auf f1");

		// Damen
		assertTrue(game.getPiece(0, 3) instanceof Queen && !game.getPiece(0, 3).isWhite(), "Schwarze Dame auf d8");
		assertTrue(game.getPiece(7, 3) instanceof Queen && game.getPiece(7, 3).isWhite(), "Weiße Dame auf d1");

		// Könige
		assertTrue(game.getPiece(0, 4) instanceof King && !game.getPiece(0, 4).isWhite(), "Schwarzer König auf e8");
		assertTrue(game.getPiece(7, 4) instanceof King && game.getPiece(7, 4).isWhite(), "Weißer König auf e1");

		// Leere Felder (Reihen 2–5)
		for (int row = 2; row <= 5; row++) {
			for (int col = 0; col < 8; col++) {
				assertNull(game.getPiece(row, col), "Erwartet: leeres Feld auf (" + row + "," + col + ")");
			}
		}

		// Weiß beginnt
		assertTrue(game.isWhiteToMove(), "Weiß sollte am Zug sein");
	}

	@Test
	void testMovePieceAndUndoRedo() {
		Piece pawn = game.getPiece(6, 4); // Weißer Bauer auf e2

		game.movePiece(6, 4, 4, 4); // e2 -> e4

		// Nach dem Zug
		assertNull(game.getPiece(6, 4), "Startfeld sollte leer sein");
		assertEquals(pawn, game.getPiece(4, 4), "Bauer sollte auf Zielposition stehen");
		assertEquals(1, game.getPgnHistory().size(), "PGN-History sollte einen Zug enthalten");

		// Undo
		assertTrue(game.undo(), "Undo sollte erfolgreich sein");
		assertEquals(pawn, game.getPiece(6, 4), "Bauer sollte zurück auf Startposition sein");
		assertNull(game.getPiece(4, 4), "Zielposition sollte leer sein");
		assertTrue(game.getPgnHistory().isEmpty(), "PGN-History sollte leer sein nach Undo");

		// Redo
		assertTrue(game.redo(), "Redo sollte erfolgreich sein");
		assertNull(game.getPiece(6, 4), "Startfeld sollte leer sein nach Redo");
		assertEquals(pawn, game.getPiece(4, 4), "Bauer sollte wieder auf Zielposition stehen");
		assertEquals(1, game.getPgnHistory().size(), "PGN-History sollte den Zug wieder enthalten");
	}

	@Test
	void testInvalidMoveReturnsFalse() {
		assertFalse(game.isLegalMove(0, 0, 5, 5), "Der Zug sollte ungültig sein");
	}

	@Test
	void testCheckmateDetection() {
		Piece[][] board = new Piece[8][8];
		board[0][7] = new King(false); // Black King on h8
		board[1][6] = new Queen(true); // White Queen on g7
		board[2][5] = new King(true); // White King on f6

		game.setBoard(board);
		game.setWhiteToMove(false); // Black to move

		assertTrue(game.isCheckmate(), "Expected checkmate (black king is in check and has no legal moves)");
	}

	@Test
	void testStalemateDetection() {
		Piece[][] board = new Piece[8][8];
		board[0][7] = new King(false); // Black King on h8
		board[1][5] = new King(true); // White King on f7
		board[2][6] = new Queen(true); // White Queen on g6

		game.setBoard(board);
		game.setWhiteToMove(false); // Black to move

		assertTrue(game.isStalemate(), "Expected stalemate (black has no legal moves and is not in check)");
	}

	@Test
	void testCanCastleLogic() {
		// Figuren zwischen König und Turm entfernen
		game.setBoard(game.getBoard());
		game.getBoard()[7][5] = null; // Läufer auf f1 entfernen
		game.getBoard()[7][6] = null; // Springer auf g1 entfernen

		assertTrue(game.canCastle(true, 7, 4, 7, 6), "White should be able to castle kingside");

		game.movePiece(7, 4, 7, 6); // Rochade ausführen
		assertFalse(game.canCastle(true, 7, 4, 7, 6), "White should no longer be able to castle after moving king");
	}

	@Test
	void testSwitchPlayer() {
		game.switchPlayer();
		assertFalse(game.isWhiteToMove(), "Nach dem Spielerwechsel sollte Schwarz am Zug sein");
	}

	@Test
	void testIsCurrentPlayersPiece() {
		assertTrue(game.isCurrentPlayersPiece(game.getPiece(6, 4)), "Die Figur von Weiß sollte als eigene erkannt werden.");
		game.switchPlayer();
		assertFalse(game.isCurrentPlayersPiece(game.getPiece(6, 4)), "Die weiße Figur sollte bei Schwarz nicht als eigene gelten.");
	}


	@Test
	void testMoveNumberIncrement() {
		int before = game.getMoveNumber();
		game.incrementMoveNumber();
		assertEquals(before + 1, game.getMoveNumber(), "Die Zugnummer sollte um 1 erhöht werden.");
	}

	@Test
	void testPeekLastMove() {
		Piece movedPiece = game.getPiece(6, 4); // e2 (Weißer Bauer)
		game.movePiece(6, 4, 4, 4); // e2 -> e4

		Move lastMove = game.peekLastMove();
		assertNotNull(lastMove, "Der letzte Zug sollte nicht null sein");

		assertEquals(6, lastMove.fromRow, "fromRow sollte 6 sein (e2)");
		assertEquals(4, lastMove.fromCol, "fromCol sollte 4 sein (e)");
		assertEquals(4, lastMove.toRow, "toRow sollte 4 sein (e4)");
		assertEquals(4, lastMove.toCol, "toCol sollte 4 sein (e)");

		assertEquals(movedPiece, lastMove.movedPiece, "Die gezogene Figur sollte korrekt sein");
		assertEquals("e4", lastMove.getSan(), "Der SAN-String sollte 'e4' sein");
	}

	@Test
	void testUndoEmptyReturnsFalse() {
		ChessGame newGame = new ChessGame();
		newGame.undo();
		assertNull(newGame.peekLastMove(), "Nach einem Undo ohne Zug sollte kein letzter Zug vorhanden sein.");
		assertFalse(newGame.undo(), "Undo sollte false zurückgeben, wenn keine Züge vorhanden sind.");
	}

	@Test
	void testRedoEmptyReturnsFalse() {
		ChessGame newGame = new ChessGame();
		assertFalse(newGame.redo(), "Redo sollte false zurückgeben, wenn es keinen Zug zum Wiederherstellen gibt.");
	}

	@Test
	void testHasAnyLegalMove() {
		Piece[][] board = new Piece[8][8];
		board[0][0] = new King(false);
		game.setBoard(board);
		assertTrue(game.hasAnyLegalMove(false), "Der schwarze König sollte mindestens einen legalen Zug haben.");
	}

	@Test
	void testIsKingInCheckFalseWhenSafe() {
		assertFalse(game.isKingInCheck(true), "Der weiße König sollte nicht im Schach stehen");
	}

	@Test
	void testIsKingInCheckTrue() {
		Piece[][] board = new Piece[8][8];
		board[0][0] = new King(true);
		board[1][1] = new Queen(false);
		game.setBoard(board);
		assertTrue(game.isKingInCheck(true), "Der weiße König sollte im Schach stehen");
	}
	@Test
	void testRedoHandlesCastlingAndRights() {
		// Manuelles Setup für kurze weiße Rochade (alle Felder dazwischen leer)
		Piece[][] board = new Piece[8][8];
		board[7][4] = new King(true); // e1
		board[7][7] = new Rook(true); // h1
		game.setBoard(board);
		game.setWhiteToMove(true);

		// Vor dem Zug: kurze Rochade sollte möglich sein
		assertTrue(game.canCastle(true, 7, 4, 7, 6), "Kurze Rochade sollte anfangs erlaubt sein");

		// Rochade ausführen: e1 -> g1
		game.movePiece(7, 4, 7, 6);
		assertTrue(game.getPiece(7, 6) instanceof King, "König sollte auf g1 stehen nach Rochade");
		assertTrue(game.getPiece(7, 5) instanceof Rook, "Turm sollte auf f1 stehen nach Rochade");

		// Nach der Rochade: Rochade sollte nicht mehr erlaubt sein
		assertFalse(game.canCastle(true, 7, 4, 7, 6), "Nach Rochade sollte Rochaderecht entfallen");

		// Undo
		assertTrue(game.undo(), "Undo sollte erfolgreich sein");
		assertTrue(game.getPiece(7, 4) instanceof King, "König sollte wieder auf e1 stehen");
		assertTrue(game.getPiece(7, 7) instanceof Rook, "Turm sollte wieder auf h1 stehen");
		assertTrue(game.canCastle(true, 7, 4, 7, 6), "Nach Undo sollte Rochaderecht wiederhergestellt sein");

		// Redo
		assertTrue(game.redo(), "Redo sollte erfolgreich sein");
		assertTrue(game.getPiece(7, 6) instanceof King, "König sollte wieder auf g1 stehen nach Redo");
		assertTrue(game.getPiece(7, 5) instanceof Rook, "Turm sollte wieder auf f1 stehen nach Redo");
		assertFalse(game.canCastle(true, 7, 4, 7, 6), "Nach Redo sollte Rochaderecht wieder entfernt sein");
	}

	@Test
	void testUndoAndRedoRestoreScoreAfterCheckmate() {
		// Beispiel: Fool’s Mate
		game.movePiece(6, 5, 5, 5); // f2 → f3
		game.movePiece(1, 4, 3, 4); // e7 → e5
		game.movePiece(6, 6, 4, 6); // g2 → g4
		game.movePiece(0, 3, 4, 7); // Qd8 → h4 (Matt)

		// Manuell Score setzen
		game.setP1Score(0.0f);
		game.setP2Score(1.0f);

		// Undo: letzter Zug (Mattzug) wird rückgängig gemacht
		assertTrue(game.undo(), "Undo sollte erfolgreich sein");

		// Nach Undo kein Matt mehr
		assertFalse(game.isCheckmate(), "Nach Undo sollte kein Schachmatt mehr vorliegen");

		// Score sollte zurückgesetzt sein
		assertEquals(0.0f, game.getP1Score(), "P1-Score sollte nach Undo wieder 0 sein");
		assertEquals(0.0f, game.getP2Score(), "P2-Score sollte nach Undo wieder 0 sein");

		// Redo: letzter Zug wird erneut ausgeführt
		assertTrue(game.redo(), "Redo sollte erfolgreich sein");

		// Matt sollte wieder erkannt werden
		assertTrue(game.isCheckmate(), "Nach Redo sollte wieder Schachmatt vorliegen");

		// Score sollte wiederhergestellt sein
		assertEquals(0.0f, game.getP1Score(), "P1-Score sollte nach Redo korrekt sein");
		assertEquals(1.0f, game.getP2Score(), "P2-Score sollte nach Redo wieder 1 sein");
	}

	@Test
	void testMoveBySANPerformsCorrectMove() {
		assertTrue(game.moveBySAN("e4"), "e4 sollte ein gültiger SAN-Zug sein");
		assertTrue(game.moveBySAN("e5"), "e5 sollte ein gültiger SAN-Zug sein");
		assertTrue(game.moveBySAN("Nf3"), "Nf3 sollte ein gültiger SAN-Zug sein");
		assertTrue(game.moveBySAN("Nc6"), "Nc6 sollte ein gültiger SAN-Zug sein");

		assertEquals(2, game.getMoveNumber(), "Zugnummer sollte nach 4 Halbzügen 2 sein");
		assertEquals("e4", game.getPgnHistory().get(0), "Erster SAN-Zug sollte e4 sein");
		assertEquals("e5", game.getPgnHistory().get(1), "Zweiter SAN-Zug sollte e5 sein");
	}

	@Test
	void testMoveBySANReturnsFalseForInvalidMove() {
		assertFalse(game.moveBySAN("e9"), "e9 ist kein gültiger SAN-Zug");
		assertFalse(game.moveBySAN("Zz3"), "Zz3 ist kein gültiger SAN-Zug");
		assertTrue(game.getPgnHistory().isEmpty(), "Keine Züge sollten ausgeführt worden sein");
	}

	@Test
	void testResetRestoresInitialState() {
		game.movePiece(6, 4, 4, 4); // e2 → e4
		game.movePiece(1, 4, 3, 4); // e7 → e5
		game.movePiece(7, 6, 5, 5); // Springer g1 → f3

		assertFalse(game.getPgnHistory().isEmpty(), "PGN history sollte nicht leer sein vor reset");
		assertNotNull(game.peekLastMove(), "Letzter Zug sollte vor reset vorhanden sein");

		game.reset();

		// Anfangsposition prüfen
		assertTrue(game.getPiece(0, 0) instanceof Rook && !game.getPiece(0, 0).isWhite(),
				"a8 sollte ein schwarzer Turm sein");
		assertTrue(game.getPiece(7, 4) instanceof King && game.getPiece(7, 4).isWhite(),
				"e1 sollte ein weißer König sein");

		// Stacks leer?
		assertNull(game.peekLastMove(), "Kein letzter Zug nach Reset");
		assertTrue(game.getPgnHistory().isEmpty(), "PGN history sollte leer sein");
		assertTrue(game.isWhiteToMove(), "Nach Reset sollte Weiß am Zug sein");
		assertEquals(1, game.getMoveNumber(), "Zugnummer sollte auf 1 zurückgesetzt werden");
	}
}
