package model;

/**
 * Repräsentiert eine Dame im Schachspiel.
 * <p>
 * Die Dame kann sich beliebig weit gerade oder diagonal bewegen,
 * solange keine Figur den Weg blockiert.
 */
public class Queen extends Piece {

    /**
     * Erstellt eine Dame mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Queen(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob ein gegebener Zug für die Dame gültig ist.
     * <p>
     * Gültig ist eine beliebig lange Bewegung entlang einer Reihe, Spalte oder Diagonale,
     * solange alle Zwischenfelder frei sind. Das Zielfeld muss leer oder gegnerisch sein.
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

        // Gültig nur bei gerader oder diagonaler Bewegung
        if (rowDiff != 0 && colDiff != 0 && rowDiff != colDiff) {
            return false;
        }

        int rowDirection = Integer.compare(toRow, fromRow);
        int colDirection = Integer.compare(toCol, fromCol);

        int row = fromRow + rowDirection;
        int col = fromCol + colDirection;

        // Prüfe, ob auf dem Weg eine Figur steht
        while (row != toRow || col != toCol) {
            if (board[row][col] != null) return false;
            row += rowDirection;
            col += colDirection;
        }

        // Zielfeld muss leer oder von gegnerischer Figur besetzt sein
        Piece target = board[toRow][toCol];
        return target == null || target.isWhite() != this.isWhite();
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_queen.png" : "black_queen.png";
    }

    /**
     * Gibt das PGN-Symbol für die Dame zurück ("Q").
     */
    @Override
    public String getPGNSymbol() {
        return "Q";
    }
}
