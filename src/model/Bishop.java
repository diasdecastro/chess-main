package model;

/**
 * Repräsentiert einen Läufer im Schachspiel.
 * <p>
 * Ein Läufer kann sich beliebig weit diagonal bewegen, solange keine Figur im Weg steht.
 */
public class Bishop extends Piece {

    /**
     * Erstellt einen neuen Läufer mit gegebener Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Bishop(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob ein gegebener Zug für den Läufer gültig ist.
     * <p>
     * Der Zug muss diagonal verlaufen, darf nicht durch andere Figuren blockiert sein
     * und darf nur auf ein leeres oder von einer gegnerischen Figur belegtes Feld führen.
     *
     * @param fromRow Zeile des Startfelds (0–7)
     * @param fromCol Spalte des Startfelds (0–7)
     * @param toRow   Zeile des Zielfelds (0–7)
     * @param toCol   Spalte des Zielfelds (0–7)
     * @param board   Das aktuelle Spielfeld
     * @param game    Das aktuelle Spiel (für Kontext, falls nötig)
     * @return {@code true}, wenn der Zug regelkonform ist
     */
    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol,
                               Piece[][] board, ChessGame game) {
        int rowDiff = Math.abs(fromRow - toRow);
        int colDiff = Math.abs(fromCol - toCol);

        // Nur diagonale Züge erlaubt
        if (rowDiff != colDiff) return false;

        int rowDirection = Integer.compare(toRow, fromRow);
        int colDirection = Integer.compare(toCol, fromCol);

        int row = fromRow + rowDirection;
        int col = fromCol + colDirection;

        // Prüfe alle Felder zwischen Start und Ziel auf Blockierung
        while (row != toRow && col != toCol) {
            if (board[row][col] != null) {
                return false; // Zug blockiert
            }
            row += rowDirection;
            col += colDirection;
        }

        // Ziel-Feld darf leer oder von gegnerischer Figur belegt sein
        Piece target = board[toRow][toCol];
        return target == null || target.isWhite() != this.isWhite();
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_bishop.png" : "black_bishop.png";
    }

    /**
     * Gibt das PGN-Symbol für den Läufer zurück ("B").
     */
    @Override
    public String getPGNSymbol() {
        return "B";
    }
}
