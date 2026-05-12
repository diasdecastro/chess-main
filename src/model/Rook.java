package model;

/**
 * Repräsentiert einen Turm im Schachspiel.
 * <p>
 * Der Turm kann sich beliebig weit vertikal oder horizontal bewegen,
 * solange keine andere Figur im Weg steht.
 */
public class Rook extends Piece {

    /**
     * Erstellt einen Turm mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Rook(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob ein gegebener Zug für den Turm gültig ist.
     * <p>
     * Gültig ist jede Bewegung entlang einer Zeile oder Spalte,
     * sofern alle Zwischenfelder leer sind. Das Zielfeld muss leer
     * oder von einer gegnerischen Figur besetzt sein.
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
        // Keine diagonalen Züge erlaubt
        if (fromRow != toRow && fromCol != toCol) {
            return false;
        }

        int rowDirection = Integer.compare(toRow, fromRow);
        int colDirection = Integer.compare(toCol, fromCol);

        int row = fromRow + rowDirection;
        int col = fromCol + colDirection;

        // Überprüfe alle Zwischenfelder auf Blockaden
        while (row != toRow || col != toCol) {
            if (board[row][col] != null) {
                return false;
            }
            row += rowDirection;
            col += colDirection;
        }

        // Ziel-Feld muss leer oder gegnerisch sein
        Piece target = board[toRow][toCol];
        return target == null || target.isWhite() != this.isWhite();
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_rook.png" : "black_rook.png";
    }

    /**
     * Gibt das PGN-Symbol für den Turm zurück ("R").
     */
    @Override
    public String getPGNSymbol() {
        return "R";
    }
}
