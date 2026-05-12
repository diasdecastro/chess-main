package controller;

import model.ChessGame;
import utils.ChessGameIO;
import view.BoardPanel;
import view.ChessGUI;
import view.GhostGlassPane;

import javax.swing.*;
import java.io.File;
import java.io.IOException;

/**
 * Der zentrale Controller für das Schachspiel. Koordiniert die Interaktion
 * zwischen GUI, Spiellogik (ChessGame) und dem Spielfeld (BoardPanel).
 * Behandelt Spielstandaktionen wie Speichern, Laden, Undo und Redo.
 */
public class ChessGameController {
	private final ChessGUI gui;
	private final ChessGame game;
	private final BoardPanel board;

	/**
	 * Erstellt einen neuen Spielcontroller und initialisiert GUI-Komponenten.
	 *
	 * @param gui        die Haupt-GUI-Oberfläche
	 * @param turnLabel  JLabel zur Anzeige des aktuellen Spielzugs
	 * @param checkLabel JLabel zur Anzeige von Schachstatus
	 * @param ghostPane  das transparente Overlay für Drag-and-Drop
	 */
	public ChessGameController(ChessGUI gui, JLabel turnLabel, JLabel checkLabel, GhostGlassPane ghostPane) {
		this.gui = gui;
		this.game = new ChessGame();
		this.board = new BoardPanel(turnLabel, checkLabel, gui, ghostPane, this);
	}

	/**
	 * Gibt das Spielfeld-Panel zurück.
	 *
	 * @return die BoardPanel-Instanz
	 */
	public BoardPanel getBoardPanel() {
		return board;
	}

	/**
	 * Gibt die Spiellogik zurück.
	 *
	 * @return die ChessGame-Instanz
	 */
	public ChessGame getGame() {
		return game;
	}

	/**
	 * Gibt den aktuellen Spielstand als String zurück (z. B. "1.0–0.0").
	 *
	 * @return Spielstand als String
	 */
	public String getGameScore() {
		return game.getScoreString();
	}

	/**
	 * Speichert den aktuellen Spielzustand in eine Datei.
	 *
	 * @param file die Zieldatei
	 * @throws IOException falls beim Schreiben ein Fehler auftritt
	 */
	public void handleSave(File file) throws IOException {
		ChessGameIO.saveGame(game, file);
	}

	/**
	 * Lädt ein gespeichertes Spiel aus einer Datei und aktualisiert die Oberfläche.
	 *
	 * @param file die Quelldatei
	 */
	public void handleLoad(File file) {
		try {
			ChessGameIO.loadGame(game, file);
			board.refresh();
			gui.setPGNScore();
			gui.rebuildPGNMoves();
			board.resetHighlighting();
			board.clearLastMoveHighlights();
			var last = game.peekLastMove();
			if (last != null) {
				board.markLastMove(last.fromRow, last.fromCol, last.toRow, last.toCol);
			}
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(gui, "Spiel laden fehlgeschlagen: " + ex.getMessage());
		}
	}

	/**
	 * Führt einen Zug rückgängig aus, wenn möglich, und aktualisiert die
	 * Oberfläche.
	 */
	public void undo() {
		if (game.undo()) {
			board.refresh();
			gui.rebuildPGNMoves();
			gui.setPGNScore();
			board.resetHighlighting();
			board.clearLastMoveHighlights();
			var last = game.peekLastMove();
			if (last != null) {
				board.markLastMove(last.fromRow, last.fromCol, last.toRow, last.toCol);
			}
		}
	}

	/**
	 * Wiederholt den letzten rückgängig gemachten Zug, wenn möglich, und
	 * aktualisiert die Oberfläche.
	 */
	public void redo() {
		if (game.redo()) {
			board.refresh();
			gui.rebuildPGNMoves();
			gui.setPGNScore();
			board.resetHighlighting();
			board.clearLastMoveHighlights();
			var last = game.peekLastMove();
			if (last != null) {
				board.markLastMove(last.fromRow, last.fromCol, last.toRow, last.toCol);
			}
		}
	}
	/**
	 * setzt die Namen der Spieler fest.
	 * 
	 * @param white, black, Eingaben für die Spielernamen 
	 */
	public void setPlayerNames(String white, String black) {
	    game.setWhitePlayer(white);
	    game.setBlackPlayer(black);
	}
	/**
	 * Gibt den Namen des weißen Spielers zurück.
	 * <p>
	 * Diese Methode stellt der View (z. B. GUI) Zugriff auf die im Modell
	 * gespeicherten Spielernamen bereit, ohne direkt auf das Modell zuzugreifen.
	 *
	 * @return Der Name des weißen Spielers
	 */
	public String getWhitePlayerName() {
	    return game.getWhitePlayer();
	}

	/**
	 * Gibt den Namen des schwarzen Spielers zurück.
	 * <p>
	 * Diese Methode stellt der View (z. B. GUI) Zugriff auf die im Modell
	 * gespeicherten Spielernamen bereit, ohne direkt auf das Modell zuzugreifen.
	 *
	 * @return Der Name des schwarzen Spielers
	 */
	public String getBlackPlayerName() {
	    return game.getBlackPlayer();
	}
}
