package view;

import javax.swing.*;
import java.awt.*;

/**
 * Darstellung eines einzelnen Feldes auf dem Schachbrett.
 * <p>
 * Zeigt eine Figur, Auswahl- und Zug-Markierungen sowie das Highlight für den letzten Zug.
 */
public class SquarePanel extends JPanel {
	private static final long serialVersionUID = 1L;

	private ImageIcon icon;
	private boolean highlighted = false;
	private final int row;
	private final int col;
	private boolean legalIndicator = false;
	private boolean lastMoveHighlight = false;

	/**
	 * Erstellt ein Feld an gegebener Position mit der passenden Hintergrundfarbe.
	 *
	 * @param row Zeile (0–7)
	 * @param col Spalte (0–7)
	 */
	public SquarePanel(int row, int col) {
		this.row = row;
		this.col = col;

		setPreferredSize(new Dimension(80, 80));
		setOpaque(true);

		setBackground((row + col) % 2 == 0 ? new Color(118, 150, 86) : new Color(239, 238, 210));

		setFocusable(true);
		requestFocusInWindow();
	}

	/**
	 * Setzt eine Figur (als Icon) auf dieses Feld.
	 */
	public void setPiece(ImageIcon icon) {
		this.icon = icon;
		revalidate();
		repaint();
	}

	/** Entfernt die Figur von diesem Feld. */
	public void clearPiece() {
		this.icon = null;
		repaint();
	}

	/**
	 * Markiert dieses Feld als ausgewählt (z. B. für Spielerinteraktion).
	 */
	public void setHighlighted(boolean h) {
		this.highlighted = h;
		revalidate();
		repaint();
	}

	public int getRow() {
		return row;
	}

	public int getCol() {
		return col;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	/**
	 * Aktiviert oder deaktiviert den grünen Indikator für legale Züge.
	 */
	public void setLegalIndicator(boolean on) {
		legalIndicator = on;
		repaint();
	}

	/**
	 * Aktiviert oder deaktiviert das Highlight für den zuletzt ausgeführten Zug.
	 */
	public void setLastMoveHighlight(boolean on) {
		lastMoveHighlight = on;
		repaint();
	}

	/**
	 * Zeichnet das Feld, inklusive Figur, Auswahlrahmen, Markierungen.
	 */
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// Highlight für letzten Zug
		if (lastMoveHighlight) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setColor(new Color(255, 255, 0, 80));
			g2.fillRect(0, 0, getWidth(), getHeight());
			g2.dispose();
		}

		// Zeichne Figur
		if (icon != null) {
			int x = (getWidth() - icon.getIconWidth()) / 2;
			int y = (getHeight() - icon.getIconHeight()) / 2;
			g.drawImage(icon.getImage(), x, y, this);
		}

		// Auswahlrahmen
		if (highlighted) {
			setBorder(BorderFactory.createLineBorder(Color.RED, 3));
		} else {
			setBorder(null);
		}

		// Indikator für legalen Zug (grüner Kreis)
		if (legalIndicator) {
			int diameter = Math.min(getWidth(), getHeight()) / 4;
			int x = (getWidth() - diameter) / 2;
			int y = (getHeight() - diameter) / 2;
			g.setColor(new Color(0, 160, 0));
			g.fillOval(x, y, diameter, diameter);
		}
	}
}
