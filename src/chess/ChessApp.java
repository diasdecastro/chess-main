package chess;

import javax.swing.SwingUtilities;
import view.ChessGUI;

/**
 * Einstiegspunkt der Schach-Anwendung.
 * Initialisiert die grafische Benutzeroberfläche im Event Dispatch Thread.
 */
public class ChessApp {

    /**
     * Startet die Anwendung.
     *
     * @param args Kommandozeilenargumente (werden ignoriert)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ChessGUI();
        });
    }
}