package view;

import javax.swing.*;
import java.awt.*;

/**
 * Transparentes Overlay für Drag-&-Drop-Vorgänge auf dem Schachbrett.
 * <p>
 * Zeichnet ein halbtransparentes Bild der Figuren, das sich mit der Maus bewegt.
 */
public class GhostGlassPane extends JComponent {
	private static final long serialVersionUID = 1L;

	private Image image;
	private Point location;

	/**
	 * Setzt das anzuzeigende Bild.
	 *
	 * @param image Das Bild, das gezeichnet werden soll
	 */
	public void setImage(Image image) {
		this.image = image;
	}

	/**
	 * Setzt die Position des Bildes auf dem Overlay.
	 * Löst Neuzeichnung aus.
	 *
	 * @param location Mausposition im Fenster
	 */
	public void setLocation(Point location) {
		this.location = location;
		repaint();
	}

	/**
	 * Entfernt das Bild und setzt die Position zurück.
	 * Löst Neuzeichnung aus.
	 */
	public void clear() {
		this.image = null;
		this.location = null;
		repaint();
	}

	/**
	 * Zeichnet das Bild halbtransparent an der aktuellen Mausposition.
	 */
	@Override
	protected void paintComponent(Graphics g) {
		if (image != null && location != null) {
			Graphics2D g2 = (Graphics2D) g;
			// Zeichne halbtransparentes Bild zentriert um die Mausposition
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
			g.drawImage(image,
					location.x - image.getWidth(null) / 2,
					location.y - image.getHeight(null) / 2,
					this);
		}
	}
}
