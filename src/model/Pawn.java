package model;

/**
 * Repräsentiert einen Bauern im Schachspiel.
 * <p>
 * Ein Bauer kann sich ein Feld vorwärts bewegen, vom Startfeld aus zwei Felder, 
 * und diagonal schlagen. En-passant und Promotion werden außerhalb dieser Methode behandelt.
 */
public class Pawn extends Piece {

    /**
     * Erstellt einen Bauern mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Pawn(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob ein gegebener Zug für den Bauern gültig ist.
     * <p>
     * Gültig ist:
     * <ul>
     *     <li>ein Vorwärtszug um ein Feld auf ein freies Feld</li>
     *     <li>vom Startfeld aus ein Doppelschritt, wenn beide Felder frei sind</li>
     *     <li>ein diagonaler Zug um ein Feld, wenn dort eine gegnerische Figur steht</li>
     * </ul>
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
        int direction = white ? -1 : 1;
        int startRow = white ? 6 : 1;

        // Vorwärtsbewegung (ohne Schlagen)
        if (fromCol == toCol && board[toRow][toCol] == null) {
            if (toRow == fromRow + direction) return true;

            // Doppelschritt vom Startfeld
            if (fromRow == startRow &&
                toRow == fromRow + 2 * direction &&
                board[fromRow + direction][toCol] == null)
                return true;
        }

        // Diagonales Schlagen
        if (Math.abs(toCol - fromCol) == 1 && toRow == fromRow + direction) {
            Piece target = board[toRow][toCol];
            if (target != null && target.isWhite() != this.isWhite()) {
                return true;
            }
        }

        return false;
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_pawn.png" : "black_pawn.png";
    }

    /**
     * Gibt das PGN-Symbol für den Bauern zurück.
     * <p>
     * Für Bauern ist das Symbol ein leerer String.
     */
    @Override
    public String getPGNSymbol() {
        return "";
    }
}
