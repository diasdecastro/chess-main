package model;

/**
 * Repräsentiert einen König im Schachspiel.
 * <p>
 * Der König kann sich ein Feld in jede Richtung bewegen oder rochieren, sofern erlaubt.
 */
public class King extends Piece {

    /**
     * Erstellt einen König mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public King(boolean white) {
        super(white);
    }

    /**
     * Prüft, ob der Zug des Königs gültig ist.
     * <p>
     * Gültig ist entweder:
     * <ul>
     *     <li>ein einfacher Zug auf ein benachbartes Feld</li>
     *     <li>oder eine Rochade über zwei Felder auf der Grundreihe, wenn {@link ChessGame#canCastle} dies erlaubt</li>
     * </ul>
     *
     * @param fr    Ausgangsreihe
     * @param fc    Ausgangsspalte
     * @param tr    Zielreihe
     * @param tc    Zielspalte
     * @param board Das Spielfeld
     * @param game  Spielkontext für Rochadeprüfung
     * @return {@code true}, wenn der Zug regelkonform ist
     */
    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc,
                               Piece[][] board, ChessGame game) {
        int dr = Math.abs(fr - tr);
        int dc = Math.abs(fc - tc);

        // 1) Normale Bewegung (ein Feld in jede Richtung)
        if (dr <= 1 && dc <= 1) {
            Piece target = board[tr][tc];
            return target == null || target.isWhite() != this.isWhite();
        }

        // 2) Rochade (zwei Felder auf der Grundreihe)
        if (dr == 0 && dc == 2) {
            return game.canCastle(this.isWhite(), fr, fc, tr, tc);
        }

        // 3) Anderes ist ungültig
        return false;
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
        return white ? "white_king.png" : "black_king.png";
    }

    /**
     * Gibt das PGN-Symbol für den König zurück ("K").
     */
    @Override
    public String getPGNSymbol() {
        return "K";
    }
}
