package model.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.ChessGame;
import model.Pawn;
import model.Piece;
import model.Rook;

import static org.junit.jupiter.api.Assertions.*;

class RookTest {

    private Rook whiteRook;
    private Piece[][] board;
    private ChessGame game;

    @BeforeEach
    void setUp() {
        whiteRook = new Rook(true);
        board = new Piece[8][8];
        game = new ChessGame(); // falls notwendig, kann durch ein Mock ersetzt werden
    }

    @Test
    void testValidVerticalMove() {
        board[4][4] = whiteRook;
        assertTrue(whiteRook.isValidMove(4, 4, 0, 4, board, game), "Turm darf vertikal nach oben ziehen");
        assertTrue(whiteRook.isValidMove(4, 4, 7, 4, board, game), "Turm darf vertikal nach unten ziehen");
    }

    @Test
    void testValidHorizontalMove() {
        board[4][4] = whiteRook;
        assertTrue(whiteRook.isValidMove(4, 4, 4, 0, board, game), "Turm darf horizontal nach links ziehen");
        assertTrue(whiteRook.isValidMove(4, 4, 4, 7, board, game), "Turm darf horizontal nach rechts ziehen");
    }

    @Test
    void testBlockedMoveFails() {
        board[4][4] = whiteRook;
        board[4][5] = new Pawn(true); // eigene Figur blockiert
        assertFalse(whiteRook.isValidMove(4, 4, 4, 7, board, game), "Zug sollte fehlschlagen, wenn Blockierung vorhanden ist");
    }

    @Test
    void testCaptureEnemy() {
        board[4][4] = whiteRook;
        board[4][6] = new Pawn(false); // gegnerischer Bauer
        assertTrue(whiteRook.isValidMove(4, 4, 4, 6, board, game), "Turm darf gegnerische Figur schlagen");
    }

    @Test
    void testCannotCaptureOwnPiece() {
        board[4][4] = whiteRook;
        board[4][6] = new Pawn(true); // eigene Figur
        assertFalse(whiteRook.isValidMove(4, 4, 4, 6, board, game), "Turm darf eigene Figur nicht schlagen");
    }

    @Test
    void testInvalidDiagonalMove() {
        board[4][4] = whiteRook;
        assertFalse(whiteRook.isValidMove(4, 4, 6, 6, board, game), "Turm darf nicht diagonal ziehen");
    }

    @Test
    void testSameSquareMoveIsInvalid() {
        board[4][4] = whiteRook;
        assertFalse(whiteRook.isValidMove(4, 4, 4, 4, board, game), "Bewegung auf dasselbe Feld ist ungültig");
    }
}
