package model.tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    private Piece[][] board;
    private ChessGame game;
    private Pawn pawn;

    @BeforeEach
    void setUp() {
        board = new Piece[8][8];
        game = new ChessGame();
        pawn = new Pawn(true);
    }

    @Test
    void testPawnSingleStep() {
        board[6][4] = pawn;
        assertTrue(pawn.isValidMove(6, 4, 5, 4, board, game), "Bauer darf ein Feld vorwärts ziehen");
    }

    @Test
    void testPawnDoubleStepFromStart() {
        board[6][4] = pawn;
        assertTrue(pawn.isValidMove(6, 4, 4, 4, board, game), "Bauer darf zwei Felder vorwärts ziehen vom Start");
    }

    @Test
    void testPawnDoubleStepBlocked() {
        board[6][4] = pawn;
        board[5][4] = new Pawn(false); // blockiert
        assertFalse(pawn.isValidMove(6, 4, 4, 4, board, game), "Zug über blockiertes Feld nicht erlaubt");
    }

    @Test
    void testPawnCannotMoveBackward() {
        board[5][4] = pawn;
        assertFalse(pawn.isValidMove(5, 4, 6, 4, board, game), "Bauer darf nicht rückwärts ziehen");
    }

    @Test
    void testPawnCaptureDiagonal() {
        board[6][4] = pawn;
        board[5][5] = new Pawn(false); // schwarzer Gegner
        assertTrue(pawn.isValidMove(6, 4, 5, 5, board, game), "Bauer darf diagonal schlagen");
    }

    @Test
    void testPawnCannotCaptureEmptyDiagonal() {
        board[6][4] = pawn;
        assertFalse(pawn.isValidMove(6, 4, 5, 5, board, game), "Bauer darf nicht diagonal auf leeres Feld ziehen");
    }
}
