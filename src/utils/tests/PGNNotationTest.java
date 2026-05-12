package utils.tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.PGNNotation;

import static org.junit.jupiter.api.Assertions.*;

public class PGNNotationTest {

    private ChessGame game;

    @BeforeEach
    void setUp() {
        game = new ChessGame();
    }

    @Test
    void testSimplePawnMove() {
        String san = PGNNotation.toSAN(game, 6, 4, 4, 4); // e2 → e4
        assertEquals("e4", san, "Der Bauer sollte korrekt als 'e4' notiert werden.");
    }

    @Test
    void testPawnCapture() {
        game.getBoard()[5][3] = new Pawn(false); // schwarzer Bauer auf d3
        String san = PGNNotation.toSAN(game, 6, 4, 5, 3); // e2 × d3
        assertEquals("exd3", san, "Der Bauer sollte als 'exd3' (Schlagen auf d3) notiert werden.");
    }

    @Test
    void testKnightMove() {
        game.movePiece(6, 6, 5, 6); // Platz machen
        game.movePiece(7, 6, 5, 5); // Springer g1 → f3
        String san = PGNNotation.toSAN(game, 5, 5, 3, 4); // f3 → e5
        assertEquals("Ne5", san, "Der Springer sollte als 'Ne5' notiert werden.");
    }

    @Test
    void testCastlingKingside() {
        game.getBoard()[7][5] = null;
        game.getBoard()[7][6] = null;
        String san = PGNNotation.toSAN(game, 7, 4, 7, 6); // e1 → g1 (kurze Rochade)
        assertEquals("O-O", san, "Kurze Rochade sollte als 'O-O' notiert werden.");
    }

    @Test
    void testCastlingQueenside() {
        game.getBoard()[7][1] = null;
        game.getBoard()[7][2] = null;
        game.getBoard()[7][3] = null;
        String san = PGNNotation.toSAN(game, 7, 4, 7, 2); // e1 → c1 (lange Rochade)
        assertEquals("O-O-O", san, "Lange Rochade sollte als 'O-O-O' notiert werden.");
    }

    @Test
    void testPromotion() {
        game.getBoard()[1][0] = new Pawn(true);
        game.getBoard()[0][0] = null;
        String san = PGNNotation.toSAN(game, 1, 0, 0, 0);
        assertEquals("a8=Q", san, "Die Umwandlung sollte als 'a8=Q' notiert werden.");
    }

    @Test
    void testCheckNotation() {
        game.getBoard()[4][4] = new Queen(true); // e4
        game.getBoard()[0][4] = new King(false); // e8
        game.getBoard()[1][4] = null;
        game.getBoard()[2][4] = null;
        game.getBoard()[3][4] = null;
        game.setWhiteToMove(true);

        String san = PGNNotation.toSAN(game, 4, 4, 1, 4);
        assertTrue(san.endsWith("+"), "Die Notation sollte mit '+' enden (Schach).");
    }

    // Hinweis: Bereits auf Deutsch kommentiert und korrekt, daher unverändert
//    @Test
//    void testCheckmateNotation() {
//        ...
//    }

    @Test
    void testDisambiguationByFile() {
        game.getBoard()[4][4] = new Knight(true); // Springer e4
        game.getBoard()[6][4] = new Knight(true); // Springer e2
        game.getBoard()[5][6] = null;
        String san = PGNNotation.toSAN(game, 6, 4, 5, 6); // e2 → g3
        assertEquals("N2g3", san, "Bei zwei möglichen Springern sollte die Zeile zur Unterscheidung verwendet werden.");
    }

    @Test
    void testPromotionPieceParsing() {
        Move move = new Move(6, 0, 0, 0, new Pawn(true), null, "a8=R", false,
                0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false);
        Piece result = PGNNotation.promotionPiece(move, game);
        assertTrue(result instanceof Rook, "Die Umwandlung sollte eine weiße Dame sein.");
        assertTrue(result.isWhite(), "Die umgewandelte Figur sollte weiß sein.");
    }

    @Test
    void testPromotionDefaultsToQueen() {
        Move move = new Move(6, 0, 0, 0, new Pawn(true), null, "a8", false,
                0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false);
        Piece result = PGNNotation.promotionPiece(move, game);
        assertTrue(result instanceof Queen, "Standardmäßig sollte zur Dame umgewandelt werden.");
    }
}


//@Test
//void testCheckmateNotation() {
//	// Weiß: f2 → f3
//  game.movePiece(6, 5, 5, 5);
//  game.switchPlayer();
//
//  // Schwarz: e7 → e5
//  game.movePiece(1, 4, 3, 4);
//  game.switchPlayer();
//
//  // Weiß: g2 → g4
//  game.movePiece(6, 6, 4, 6);
//  game.switchPlayer();
//
//  // Schwarz: Dame d8 → h4 (Matt)
//  game.movePiece(0, 3, 4, 7); // Ausführen des Zuges
//  game.switchPlayer();
//  String san = PGNNotation.toSAN(game, 0, 3, 4, 7); // Qd8 → h4 
//
//  assertTrue(game.isCheckmate(), "Es sollte Schachmatt sein");
//  System.out.println(san);
//  assertTrue(san.endsWith("#"), "Notation sollte Schachmatt anzeigen");
//}
