package model.tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KingTest {

    private ChessGame game;
    private Piece[][] board;
    private King whiteKing;

    @BeforeEach
    void setUp() {
        game = new ChessGame();
        board = new Piece[8][8];
        whiteKing = new King(true);
    }

    @Test
    void testOneSquareMovesAreValid() {
        board[4][4] = whiteKing;

        // Alle 8 Nachbarfelder sollten erlaubt sein
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue; // sich selbst nicht bewegen
                assertTrue(whiteKing.isValidMove(4, 4, 4 + dr, 4 + dc, board, game),
                        "König sollte auf (" + (4 + dr) + "," + (4 + dc) + ") ziehen dürfen");
            }
        }
    }

    @Test
    void testMoveBlockedByFriendlyPiece() {
        board[4][4] = whiteKing;
        board[3][4] = new Pawn(true); // eigene Figur

        assertFalse(whiteKing.isValidMove(4, 4, 3, 4, board, game),
                "König darf nicht auf Feld mit eigener Figur ziehen");
    }

    @Test
    void testCaptureOpponentPiece() {
        board[4][4] = whiteKing;
        board[5][5] = new Pawn(false); // gegnerische Figur

        assertTrue(whiteKing.isValidMove(4, 4, 5, 5, board, game),
                "König darf gegnerische Figur schlagen");
    }

    @Test
    void testInvalidTwoSquareMove() {
        board[4][4] = whiteKing;

        assertFalse(whiteKing.isValidMove(4, 4, 6, 4, board, game),
                "König darf nicht zwei Felder ziehen");
    }
}
