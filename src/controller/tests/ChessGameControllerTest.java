package controller.tests;

import model.ChessGame;
import model.Pawn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.ChessGameController;
import view.ChessGUI;
import view.GhostGlassPane;

import javax.swing.JLabel;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;

public class ChessGameControllerTest {

	private ChessGameController controller;
	private ChessGUIStub guiStub;
	private JLabel turnLabel;
	private JLabel checkLabel;
	private GhostGlassPane ghostPane;
	private ChessGame game;

	@BeforeEach
	void setUp() {
		guiStub = new ChessGUIStub();
		turnLabel = new JLabel();
		checkLabel = new JLabel();
		ghostPane = new GhostGlassPane();
		controller = new ChessGameController(guiStub, turnLabel, checkLabel, ghostPane);
		game = controller.getGame();
	}

	@Test
	void testGameIsInitialized() {
		assertNotNull(controller.getGame(), "Das Spielobjekt sollte nach der Initialisierung nicht null sein.");
	}

	@Test
	void testBoardIsInitialized() {
		assertNotNull(controller.getBoardPanel(),
				"Das Schachbrett (BoardPanel) sollte nach der Initialisierung nicht null sein.");
	}

	@Test
	void testUndoOnEmptyHistoryDoesNothing() {
		assertFalse(game.undo(), "Undo sollte false zurückgeben, wenn keine Züge gemacht wurden.");
		controller.undo(); // Sollte keine Exception werfen
	}

	@Test
	void testRedoOnEmptyHistoryDoesNothing() {
		assertFalse(game.redo(), "Redo sollte false zurückgeben, wenn keine Züge rückgängig gemacht wurden.");
		controller.redo(); // Sollte keine Exception werfen
	}

	@Test
	void undo_shouldUndoMoveWhenAvailable() {
		game.movePiece(6, 4, 4, 4); // e2 auf e4

		controller.undo();

		assertNull(game.getPiece(4, 4), "Das Zielfeld sollte nach Undo leer sein.");
		assertNotNull(game.getPiece(6, 4), "Die Figur sollte nach Undo wieder am Ursprungsfeld stehen.");
	}

	@Test
	void redo_shouldRedoMoveWhenAvailable() {
		game.movePiece(6, 4, 4, 4); // e2 auf e4
		controller.undo();

		controller.redo();

		assertNotNull(game.getPiece(4, 4), "Nach Redo sollte sich die Figur wieder auf dem Zielfeld befinden.");
		assertNull(game.getPiece(6, 4), "Nach Redo sollte das Startfeld leer sein.");
	}

	@Test
	void testUndoAfterMove() {
		game.movePiece(6, 4, 4, 4); // e2 auf e4
		assertTrue(game.undo(), "Undo sollte true zurückgeben, wenn ein Zug rückgängig gemacht wurde.");
	}

	@Test
	void testRedoAfterUndo() {
		game.movePiece(6, 4, 4, 4); // e2 auf e4
		game.undo();
		assertTrue(game.redo(),
				"Redo sollte true zurückgeben, wenn ein rückgängig gemachter Zug erneut ausgeführt wurde.");
	}

	@Test
	void testSaveGameWritesToFile() throws IOException {
		File tempFile = File.createTempFile("chess_test_save", ".txt");
		tempFile.deleteOnExit();

		game.movePiece(6, 4, 4, 4); // e2 auf e4
		controller.handleSave(tempFile);

		assertTrue(tempFile.length() > 0, "Die gespeicherte Datei sollte nicht leer sein.");
	}

	@Test
	void testLoadGameRestoresBoard() throws IOException {
		File tempFile = File.createTempFile("chess_test_load", ".pgn");
		tempFile.deleteOnExit();

		assertNull(controller.getGame().getPiece(4, 4));
		controller.getGame().movePiece(6, 4, 4, 4);
		controller.handleSave(tempFile);
		controller.handleLoad(tempFile);

		assertTrue(controller.getGame().getPiece(4, 4) instanceof Pawn,
				"Nach dem Laden sollte ein Bauer auf dem Zielfeld stehen.");
		assertNull(controller.getGame().getPiece(6, 4), "Das Startfeld sollte nach dem Laden leer sein.");
	}

	// Minimal stub implementation of ChessGUI that only satisfies the interface
	static class ChessGUIStub extends ChessGUI {
		private static final long serialVersionUID = 1L;

		public void rebuildPGNMoves() {
			// do nothing
		}
	}

}
