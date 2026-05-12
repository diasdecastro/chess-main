package model.tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueenTest {

    private Piece[][] board;
    private ChessGame game;
    private Queen whiteQueen;

    @BeforeEach
    void setUp() {
        board = new Piece[8][8];
        game = new ChessGame();
        whiteQueen = new Queen(true);
    }
    
    @Test
    void testQueenValidStraightMoves() {
        board[4][4] = whiteQueen;

        assertTrue(whiteQueen.isValidMove(4, 4, 4, 0, board, game), "Horizontal nach links");
        assertTrue(whiteQueen.isValidMove(4, 4, 4, 7, board, game), "Horizontal nach rechts");
        assertTrue(whiteQueen.isValidMove(4, 4, 0, 4, board, game), "Vertikal nach oben");
        assertTrue(whiteQueen.isValidMove(4, 4, 7, 4, board, game), "Vertikal nach unten");
    }

    @Test
    void testQueenValidDiagonalMoves() {
        board[4][4] = whiteQueen;

        assertTrue(whiteQueen.isValidMove(4, 4, 0, 0, board, game), "Diagonale nach oben links");
        assertTrue(whiteQueen.isValidMove(4, 4, 1, 7, board, game), "Diagonale nach oben rechts");
        assertTrue(whiteQueen.isValidMove(4, 4, 7, 7, board, game), "Diagonale nach unten rechts");
        assertTrue(whiteQueen.isValidMove(4, 4, 7, 1, board, game), "Diagonale nach unten links");
    }

    @Test
    void testQueenBlockedByPiece() {
        board[4][4] = whiteQueen;
        board[4][6] = new Pawn(true);

        assertFalse(whiteQueen.isValidMove(4, 4, 4, 7, board, game), "Dame kann nicht durch eigene Figur ziehen");
    }

    @Test
    void testQueenInvalidMovePattern() {
        board[4][4] = whiteQueen;

        assertFalse(whiteQueen.isValidMove(4, 4, 6, 5, board, game), "Keine gerade oder diagonale Bewegung");
    }

    @Test
    void testQueenCanCaptureEnemyPiece() {
        board[4][4] = whiteQueen;
        board[4][6] = new Rook(false); // Gegner

        assertTrue(whiteQueen.isValidMove(4, 4, 4, 6, board, game), "Dame darf gegnerische Figur schlagen");
    }

    @Test
    void testQueenCannotCaptureOwnPiece() {
        board[4][4] = whiteQueen;
        board[4][6] = new Rook(true); // eigene Figur

        assertFalse(whiteQueen.isValidMove(4, 4, 4, 6, board, game), "Dame darf keine eigene Figur schlagen");
    }
}
