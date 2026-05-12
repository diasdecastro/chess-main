package model.tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KnightTest {

    private Piece[][] board;
    private Knight whiteKnight;
    private ChessGame game;

    @BeforeEach
    void setUp() {
        board = new Piece[8][8];
        whiteKnight = new Knight(true);
        game = new ChessGame();
        game.setBoard(board);
    }

    @Test
    void testValidKnightMoves() {
        board[4][4] = whiteKnight;

        // Alle 8 L-förmigen gültigen Zielpositionen
        assertTrue(whiteKnight.isValidMove(4, 4, 6, 5, board, game), "L-Form (↓→)");
        assertTrue(whiteKnight.isValidMove(4, 4, 6, 3, board, game), "L-Form (↓←)");
        assertTrue(whiteKnight.isValidMove(4, 4, 2, 5, board, game), "L-Form (↑→)");
        assertTrue(whiteKnight.isValidMove(4, 4, 2, 3, board, game), "L-Form (↑←)");
        assertTrue(whiteKnight.isValidMove(4, 4, 5, 6, board, game), "L-Form (→↓)");
        assertTrue(whiteKnight.isValidMove(4, 4, 3, 6, board, game), "L-Form (→↑)");
        assertTrue(whiteKnight.isValidMove(4, 4, 5, 2, board, game), "L-Form (←↓)");
        assertTrue(whiteKnight.isValidMove(4, 4, 3, 2, board, game), "L-Form (←↑)");
    }

    @Test
    void testInvalidKnightMove() {
        board[4][4] = whiteKnight;

        // Keine L-Form
        assertFalse(whiteKnight.isValidMove(4, 4, 4, 5, board, game), "Horizontal move");
    }

    @Test
    void testCannotCaptureOwnPiece() {
        board[4][4] = whiteKnight;
        board[6][5] = new Pawn(true); // gleiche Farbe

        assertFalse(whiteKnight.isValidMove(4, 4, 6, 5, board, game), "Darf eigene Figur nicht schlagen");
    }

    @Test
    void testCanCaptureEnemyPiece() {
        board[4][4] = whiteKnight;
        board[6][5] = new Pawn(false); // gegnerische Farbe

        assertTrue(whiteKnight.isValidMove(4, 4, 6, 5, board, game), "Darf gegnerische Figur schlagen");
    }
}
