package controller.tests;

import controller.ChessGameController;
import controller.MoveController;
import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.*;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class MoveControllerTest {

	private ChessGame game;
	private BoardPanelStub board;
	private ChessGUIStub gui;
	private MoveController controller;
	private ChessGameController gameController;

	@BeforeEach
	void setUp() {
		JLabel turnLabel = new JLabel();
		JLabel checkLabel = new JLabel();
		GhostGlassPane ghostPane = new GhostGlassPane();
		gui = new ChessGUIStub();
		gameController = new ChessGameController(gui, turnLabel, checkLabel, ghostPane);
		board = new BoardPanelStub(turnLabel, checkLabel, gui, ghostPane, gameController);
		game = gameController.getGame();
		controller = new MoveController(game, gui, board);
	}
	
	

	@Test
	void testHandleValidMoveUpdatesBoard() {
		game.movePiece(6, 4, 4, 4); // e2 → e4 (weiß)
		game.switchPlayer();
		game.movePiece(1, 4, 3, 4); // e7 → e5 (schwarz)
		game.switchPlayer();

		controller.handleMove(7, 6, 5, 5); // Springer g1 → f3

		assertTrue(game.getPiece(5, 5) instanceof Knight, "Auf f3 sollte nach dem Zug ein Springer stehen.");
		assertNull(game.getPiece(7, 6), "Das Ursprungsfeld g1 sollte nach dem Zug leer sein.");
	}

	@Test
	void testHandleMoveDoesNothingIfPawnMovesDiagonallyWithoutCapture() {
		assertTrue(game.getPiece(6, 4) instanceof Pawn, "Auf e2 sollte ein weißer Bauer stehen.");
		assertNull(game.getPiece(5, 3), "Das Zielfeld d3 sollte leer sein.");

		controller.handleMove(6, 4, 5, 3); // e2 → d3 (ungültig, da diagonal ohne Gegner)

		assertTrue(game.getPiece(6, 4) instanceof Pawn, "Der Bauer sollte auf e2 stehen bleiben.");
		assertNull(game.getPiece(5, 3), "Das Zielfeld d3 sollte weiterhin leer sein.");
	}

	@Test
	void testStartDragReturnsTrueIfOwnPiece() {
		boolean result = controller.startDrag(6, 0); // weißer Bauer
		assertTrue(result, "StartDrag sollte true zurückgeben, wenn eine eigene Figur ausgewählt wird.");
	}

	@Test
	void testStartDragReturnsFalseIfNoPiece() {
		boolean result = controller.startDrag(4, 4); // leeres Feld
		assertFalse(result, "StartDrag sollte false zurückgeben, wenn kein Spielstein auf dem Feld ist.");
	}

	@Test
	void testStartDragReturnsFalseIfOpponentPiece() {
		game.setWhiteToMove(false); // Schwarz am Zug
		boolean result = controller.startDrag(6, 0); // weißer Bauer
		assertFalse(result, "StartDrag sollte false zurückgeben, wenn eine gegnerische Figur ausgewählt wird.");
	}

	@Test
	void testEndDragPerformsValidMove() {
		controller.endDrag(6, 4, 4, 4); // e2 → e4
		assertTrue(game.getPiece(4, 4) instanceof Pawn, "Nach dem Zug sollte der Bauer auf e4 stehen.");
		assertNull(game.getPiece(6, 4), "Das Startfeld e2 sollte nach dem Zug leer sein.");
	}


	@Test
	void testEndDragDoesNothingIfIllegalMove() {
		Piece originalStart = game.getPiece(7, 1); // Weißer Springer b1
		Piece originalTarget = game.getPiece(6, 1); // Weißer Bauer b2

		controller.endDrag(7, 1, 6, 1); // Ungültiger Zug: b1 → b2

		assertSame(originalStart, game.getPiece(7, 1), "Der Springer sollte auf b1 verbleiben.");
		assertSame(originalTarget, game.getPiece(6, 1), "Das Feld b2 sollte unverändert bleiben.");
	}

	@Test
	void testPawnPromotionTriggersHandlePromotion() {
		game.getBoard()[1][0] = new Pawn(true);
		game.getBoard()[6][0] = null;

		controller.handleMove(1, 0, 0, 0); // Promotion a7 → a8

		Piece promoted = game.getPiece(0, 0);
		assertNotNull(promoted, "Nach der Umwandlung sollte eine Figur auf a8 stehen.");
		assertFalse(promoted instanceof Pawn, "Die Figur auf a8 sollte kein Bauer mehr sein.");
	}

	@Test
	void testIncrementMoveNumberOnlyOnWhite() {
		controller.handleMove(6, 0, 4, 0); // Weiß: a2 → a4
		assertEquals(1, game.getMoveNumber(), "Zugnummer sollte nach weißem Zug 1 sein.");

		controller.handleMove(1, 0, 3, 0); // Schwarz: a7 → a5
		assertEquals(1, game.getMoveNumber(), "Zugnummer sollte sich nach schwarzem Zug nicht ändern.");

		controller.handleMove(6, 1, 4, 1); // Weiß: b2 → b4
		assertEquals(2, game.getMoveNumber(), "Zugnummer sollte nach zweitem weißen Zug 2 sein.");

		controller.handleMove(1, 1, 3, 1); // Schwarz: b7 → b5
		assertEquals(2, game.getMoveNumber(), "Zugnummer sollte sich nach schwarzem Zug weiterhin nicht ändern.");
	}

	@Test
	void testIncrementMoveNumberOnlyOnWhiteWithEndDrag() {
		controller.endDrag(6, 0, 4, 0); // Weiß: a2 → a4
		assertEquals(1, game.getMoveNumber(), "Zugnummer sollte nach weißem Zug 1 sein.");

		controller.endDrag(1, 0, 3, 0); // Schwarz: a7 → a5
		assertEquals(1, game.getMoveNumber(), "Zugnummer sollte sich nach schwarzem Zug nicht erhöhen.");

		controller.endDrag(6, 1, 4, 1); // Weiß: b2 → b4
		assertEquals(2, game.getMoveNumber(), "Zugnummer sollte nach zweitem weißen Zug 2 sein.");

		controller.endDrag(1, 1, 3, 1); // Schwarz: b7 → b5
		assertEquals(2, game.getMoveNumber(), "Zugnummer sollte sich nach schwarzem Zug nicht ändern.");
	}

	@Test
	void testCheckmateIncrementsScoreCorrectly() {
		controller.handleMove(6, 5, 5, 5); // f2 → f3
		controller.handleMove(1, 4, 3, 4); // e7 → e5
		controller.handleMove(6, 6, 4, 6); // g2 → g4
		controller.handleMove(0, 3, 4, 7); // Qd8 → h4 (Matt)

		assertTrue(game.isCheckmate(), "Das Spiel sollte mit Schachmatt enden.");
		assertEquals(1.0f, game.getP2Score(), "Spieler 2 sollte 1 Punkt erhalten.");
		assertEquals(0.0f, game.getP1Score(), "Spieler 1 sollte 0 Punkte erhalten.");
	}

	@Test
	void testHandleMoveAssignsScoreOnCheckmate() {
		game.movePiece(6, 5, 5, 5); game.switchPlayer();
		game.movePiece(1, 4, 3, 4); game.switchPlayer();
		game.movePiece(6, 6, 4, 6); game.switchPlayer();

		controller.handleMove(0, 3, 4, 7); // Qd8 → h4 (Matt)

		assertTrue(game.isCheckmate(), "Das Spiel sollte mit Schachmatt enden.");
		assertEquals(1.0f, game.getP2Score(), "Spieler 2 sollte 1 Punkt erhalten.");
		assertEquals(0.0f, game.getP1Score(), "Spieler 1 sollte 0 Punkte erhalten.");
	}

	@Test
	void testEndDragAssignsScoreOnCheckmate() {
		game.movePiece(6, 5, 5, 5); game.switchPlayer();
		game.movePiece(1, 4, 3, 4); game.switchPlayer();
		game.movePiece(6, 6, 4, 6); game.switchPlayer();

		controller.endDrag(0, 3, 4, 7); // Qd8 → h4 (Matt)

		assertTrue(game.isCheckmate(), "Das Spiel sollte mit Schachmatt enden.");
		assertEquals(1.0f, game.getP2Score(), "Spieler 2 sollte 1 Punkt erhalten.");
		assertEquals(0.0f, game.getP1Score(), "Spieler 1 sollte 0 Punkte erhalten.");
	}

	@Test
	void testHandleMoveAssignsScoreOnStalemate() {
		Piece[][] boardState = game.getBoard();
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				boardState[row][col] = null;
			}
		}

		boardState[5][5] = new King(true);   // f6
		boardState[6][6] = new Queen(true);  // g7
		boardState[7][7] = new King(false);  // h8
		game.setWhiteToMove(true);

		controller.handleMove(6, 6, 5, 6); // g7 → g6

		assertTrue(game.isStalemate(), "Das Spiel sollte im Patt enden.");
		assertEquals(0.5f, game.getP1Score(), "Beide Spieler sollten jeweils 0.5 Punkte erhalten.");
		assertEquals(0.5f, game.getP2Score(), "Beide Spieler sollten jeweils 0.5 Punkte erhalten.");
	}

	@Test
	void testEndDragAssignsScoreOnStalemate() {
		Piece[][] boardState = game.getBoard();
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				boardState[row][col] = null;
			}
		}

		boardState[5][5] = new King(true);   // f6
		boardState[6][6] = new Queen(true);  // g7
		boardState[7][7] = new King(false);  // h8
		game.setWhiteToMove(true);

		controller.endDrag(6, 6, 5, 6); // g7 → g6

		assertTrue(game.isStalemate(), "Das Spiel sollte im Patt enden.");
		assertEquals(0.5f, game.getP1Score(), "Beide Spieler sollten jeweils 0.5 Punkte erhalten.");
		assertEquals(0.5f, game.getP2Score(), "Beide Spieler sollten jeweils 0.5 Punkte erhalten.");
	}

	@Test
	void testHandlePromotionCreatesCorrectPieceAndUpdatesNotation() {
		String[] expectedNotation = { "e8=Q", "e8=R", "e8=B", "e8=N" };
		Class<?>[] expectedTypes = { Queen.class, Rook.class, Bishop.class, Knight.class };

		for (int choice = 0; choice < 4; choice++) {
			final int promotionChoice = choice;

			ChessGame localGame = new ChessGame();
			localGame.getBoard()[0][0] = new Pawn(true);

			MoveController controller = new MoveController(localGame, gui, board) {
				@Override
				protected int getPromotionChoice() {
					return promotionChoice;
				}
			};

			String notation = controller.handlePromotion(0, 0, "e8=Q");

			Piece promoted = localGame.getBoard()[0][0];
			assertNotNull(promoted, "Die Figur auf e8 sollte nach Promotion nicht null sein.");
			assertEquals(expectedTypes[choice], promoted.getClass(), "Falsche Figur nach Promotion (Wahl: " + choice + ").");
			assertTrue(promoted.isWhite(), "Die Figur sollte weiß sein.");
			assertEquals(expectedNotation[choice], notation, "Die Notation für die Promotion ist nicht korrekt.");
		}
	}


	// STUBS

	static class ChessGUIStub extends ChessGUI {
		private static final long serialVersionUID = 1L;

		public ChessGUIStub() {
			super();
		}

		@Override
		public void rebuildPGNMoves() {
			// noop
		}

		@Override
		public void setPGNScore() {
			// noop
		}
	}

	static class BoardPanelStub extends BoardPanel {
		private static final long serialVersionUID = 1L;

		public BoardPanelStub(JLabel turnLabel, JLabel checkLabel, ChessGUI gui, GhostGlassPane ghostPane,
				ChessGameController chessGameController) {
			super(turnLabel, checkLabel, gui, ghostPane, chessGameController);
		}

		@Override
		public void markLastMove(int fromRow, int fromCol, int toRow, int toCol) {
		}

		@Override
		public void updateBoardFromGame() {
		}

		@Override
		public void resetHighlighting() {
		}

		@Override
		public void clearGhost() {
		}

		@Override
		public void refresh() {
		}

		@Override
		public void highlightValidMoves(Piece piece, int row, int col) {
		}

		@Override
		public void markSelection(int row, int col) {
		}

		@Override
		public ImageIcon getSquareIcon(int row, int col) {
			return new ImageIcon();
		}

		@Override
		public void clearSquareIcon(int row, int col) {
		}

		@Override
		public void setGhostImage(Image image) {
		}
	}
}
