package model;

/**
 * Repräsentiert einen Springer im Schachspiel.
 * <p>
 * Der Springer bewegt sich in L-Form (zwei Felder in eine Richtung und eins in die andere)
 * und darf dabei über andere Figuren springen.
 */
public class Knight extends Piece {

    /**
     * Erstellt einen Springer mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Knight(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob ein gegebener Zug für den Springer gültig ist.
     * <p>
     * Gültig ist eine L-förmige Bewegung (2 Felder in eine Richtung, 1 Feld in die andere),
     * unabhängig von blockierenden Figuren. Das Zielfeld muss leer sein oder eine gegnerische Figur enthalten.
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

        // L-förmige Bewegung: 2-1 oder 1-2
        boolean validPattern = (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
        if (!validPattern) return false;

        // Ziel-Feld darf leer oder von gegnerischer Figur besetzt sein
        Piece target = board[toRow][toCol];
        return target == null || target.isWhite() != this.isWhite();
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_knight.png" : "black_knight.png";
    }

    /**
     * Gibt das PGN-Symbol für den Springer zurück ("N").
     */
    @Override
    public String getPGNSymbol() {
        return "N";
    }
}
