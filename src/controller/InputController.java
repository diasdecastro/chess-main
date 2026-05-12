package controller;

import view.BoardPanel;
import view.SquarePanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Zuständig für die Benutzerinteraktion mit dem Schachbrett.
 * Unterstützt das Bewegen von Figuren per Klick oder Drag-and-Drop.
 */
public class InputController extends MouseAdapter {
	private final BoardPanel board;
	private Point dragStart;
	private boolean dragging = false;

	/**
	 * Erstellt einen neuen Eingabe-Controller.
	 *
	 * @param board das zu steuernde Spielfeld
	 */
	public InputController(BoardPanel board) {
		this.board = board;
	}

	/**
	 * Wird aufgerufen, wenn eine Maustaste gedrückt wird.
	 * Initialisiert die Drag-Position.
	 */
	@Override
	public void mousePressed(MouseEvent e) {
		dragStart = e.getPoint();
		dragging = false;
	}

	/**
	 * Wird aufgerufen, wenn die Maustaste losgelassen wird.
	 * Führt entweder einen Klick- oder einen Drag-Zug aus.
	 */
	@Override
	public void mouseReleased(MouseEvent e) {
		board.getGhostPane().clear();

		SquarePanel square = (SquarePanel) e.getSource();
		int row = square.getRow();
		int col = square.getCol();

		if (!dragging) {
			// Klick: Auswahl oder Zug
			board.handleClick(row, col);
		} else {
			// Drag-and-Drop: Zielposition ermitteln
			Point location = SwingUtilities.convertPoint(e.getComponent(), e.getPoint(), board);
			Component c = board.getComponentAt(location);

			if (c instanceof SquarePanel targetSquare) {
				int toRow = targetSquare.getRow();
				int toCol = targetSquare.getCol();
				board.endDrag(toRow, toCol);
			}

			board.resetHighlighting();
			board.refresh();
		}

		dragStart = null;
		dragging = false;
	}

	/**
	 * Wird aufgerufen, während die Maus mit gedrückter Taste bewegt wird.
	 * Erkennt, ob ein Drag begonnen hat, und zeigt ggf. das Ghost-Bild.
	 */
	@Override
	public void mouseDragged(MouseEvent e) {
		if (dragStart == null)
			return;

		Point current = e.getPoint();
		double dx = Math.abs(current.getX() - dragStart.getX());
		double dy = Math.abs(current.getY() - dragStart.getY());

		if (dx > 5 || dy > 5) {
			if (!dragging) {
				// Drag wird erstmals erkannt
				SquarePanel square = (SquarePanel) e.getSource();
				board.startDrag(square.getRow(), square.getCol());
				dragging = true;
			}
		}

		Image ghostImage = board.getGhostImage();
		if (ghostImage != null) {
			Point global = SwingUtilities.convertPoint(e.getComponent(), e.getPoint(), board.getRootPane());
			board.getGhostPane().setLocation(global);
		}
	}
}
