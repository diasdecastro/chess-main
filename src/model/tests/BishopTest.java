package model.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Bishop;
import model.ChessGame;
import model.Pawn;
import model.Piece;

import static org.junit.jupiter.api.Assertions.*;

class BishopTest {

    private Bishop whiteBishop;
    private Piece[][] board;
    private ChessGame game;

    @BeforeEach
    void setUp() {
        whiteBishop = new Bishop(true);
        board = new Piece[8][8];
        game = new ChessGame(); // optional, kann leer bleiben
    }

    @Test
    void testValidDiagonalMoves() {
        board[4][4] = whiteBishop;

        assertTrue(whiteBishop.isValidMove(4, 4, 0, 0, board, game), "Diagonale nach oben links");
        assertTrue(whiteBishop.isValidMove(4, 4, 1, 7, board, game), "Diagonale nach oben rechts");
        assertTrue(whiteBishop.isValidMove(4, 4, 7, 7, board, game), "Diagonale nach unten rechts");
        assertTrue(whiteBishop.isValidMove(4, 4, 7, 1, board, game), "Diagonale nach unten links");
    }

    @Test
    void testBlockedDiagonalFails() {
        board[4][4] = whiteBishop;
        board[2][2] = new Pawn(true); // Blockiert den Weg

        assertFalse(whiteBishop.isValidMove(4, 4, 0, 0, board, game), "Zug sollte fehlschlagen wegen Blockierung");
    }

    @Test
    void testCannotMoveStraight() {
        board[4][4] = whiteBishop;

        assertFalse(whiteBishop.isValidMove(4, 4, 4, 0, board, game), "Läufer kann nicht horizontal ziehen");
        assertFalse(whiteBishop.isValidMove(4, 4, 0, 4, board, game), "Läufer kann nicht vertikal ziehen");
    }

    @Test
    void testCaptureEnemy() {
        board[4][4] = whiteBishop;
        board[2][2] = new Pawn(false); // Gegner

        // Freie Bahn bis zur gegnerischen Figur
        assertTrue(whiteBishop.isValidMove(4, 4, 2, 2, board, game), "Läufer darf gegnerische Figur schlagen");
    }

    @Test
    void testCannotCaptureOwnPiece() {
        board[4][4] = whiteBishop;
        board[2][2] = new Pawn(true); // Eigene Figur

        assertFalse(whiteBishop.isValidMove(4, 4, 2, 2, board, game), "Läufer darf eigene Figur nicht schlagen");
    }

    @Test
    void testSameSquareMoveIsInvalid() {
        board[4][4] = whiteBishop;
        assertFalse(whiteBishop.isValidMove(4, 4, 4, 4, board, game), "Zug auf dasselbe Feld ist ungültig");
    }
}