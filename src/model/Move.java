package model;

/**
 * Repräsentiert einen einzelnen Zug im Schachspiel.
 * <p>
 * Ein {@code Move} enthält alle Informationen, die für Rückgängig-/Wiederherstellen,
 * Rochade, Zuganzeige (SAN) und Validierung notwendig sind.
 */
public class Move {

    /** Start- und Zielposition des Zugs */
    public final int fromRow, fromCol, toRow, toCol;

    /** Die bewegte Figur und ggf. geschlagene Figur */
    public final Piece movedPiece, capturedPiece;

    /** Zug in SAN-Notation (z. B. "e4", "O-O", "Qxd5") */
    private final String san;

    /** Ob es sich um eine Rochade handelt */
    public final boolean isCastle;

    /** Start- und Zielkoordinaten des beteiligten Turms (nur bei Rochade relevant) */
    public final int rookFromRow, rookFromCol, rookToRow, rookToCol;

    /** Rochaderelevante Statusinformationen – vor dem Zug */
    public final boolean whiteKingMovedBefore;
    public final boolean blackKingMovedBefore;
    public final boolean whiteRookAMovedBefore;
    public final boolean whiteRookHMovedBefore;
    public final boolean blackRookAMovedBefore;
    public final boolean blackRookHMovedBefore;

    /** Rochaderelevante Statusinformationen – nach dem Zug */
    public final boolean whiteKingMovedAfter;
    public final boolean blackKingMovedAfter;
    public final boolean whiteRookAMovedAfter;
    public final boolean whiteRookHMovedAfter;
    public final boolean blackRookAMovedAfter;
    public final boolean blackRookHMovedAfter;

    /**
     * Erstellt ein vollständiges {@code Move}-Objekt.
     *
     * @param fromRow Ausgangsreihe
     * @param fromCol Ausgangsspalte
     * @param toRow   Zielreihe
     * @param toCol   Zielspalte
     * @param movedPiece Die bewegte Figur
     * @param capturedPiece Die ggf. geschlagene Figur
     * @param san     Zugnotation in SAN (Standard Algebraic Notation)
     * @param isCastle {@code true}, wenn es sich um eine Rochade handelt
     * @param rfr     Turm-Startreihe (nur bei Rochade)
     * @param rfc     Turm-Startspalte
     * @param rtr     Turm-Zielreihe
     * @param rtc     Turm-Zielspalte
     * @param wkB     Weißer König hat sich vor dem Zug bewegt
     * @param bkB     Schwarzer König hat sich vor dem Zug bewegt
     * @param wRaB    Weißer Turm auf a1 hat sich vor dem Zug bewegt
     * @param wRhB    Weißer Turm auf h1 hat sich vor dem Zug bewegt
     * @param bRaB    Schwarzer Turm auf a8 hat sich vor dem Zug bewegt
     * @param bRhB    Schwarzer Turm auf h8 hat sich vor dem Zug bewegt
     * @param wkA     Weißer König hat sich nach dem Zug bewegt
     * @param bkA     Schwarzer König hat sich nach dem Zug bewegt
     * @param wRaA    Weißer Turm auf a1 hat sich nach dem Zug bewegt
     * @param wRhA    Weißer Turm auf h1 hat sich nach dem Zug bewegt
     * @param bRaA    Schwarzer Turm auf a8 hat sich nach dem Zug bewegt
     * @param bRhA    Schwarzer Turm auf h8 hat sich nach dem Zug bewegt
     */
    public Move(int fromRow, int fromCol, int toRow, int toCol,
                Piece movedPiece, Piece capturedPiece, String san,
                boolean isCastle,
                int rfr, int rfc, int rtr, int rtc,
                boolean wkB, boolean bkB,
                boolean wRaB, boolean wRhB,
                boolean bRaB, boolean bRhB,
                boolean wkA, boolean bkA,
                boolean wRaA, boolean wRhA,
                boolean bRaA, boolean bRhA) {

        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;

        this.movedPiece = movedPiece;
        this.capturedPiece = capturedPiece;
        this.san = san;

        this.isCastle = isCastle;
        this.rookFromRow = rfr;
        this.rookFromCol = rfc;
        this.rookToRow = rtr;
        this.rookToCol = rtc;

        this.whiteKingMovedBefore = wkB;
        this.blackKingMovedBefore = bkB;
        this.whiteRookAMovedBefore = wRaB;
        this.whiteRookHMovedBefore = wRhB;
        this.blackRookAMovedBefore = bRaB;
        this.blackRookHMovedBefore = bRhB;

        this.whiteKingMovedAfter = wkA;
        this.blackKingMovedAfter = bkA;
        this.whiteRookAMovedAfter = wRaA;
        this.whiteRookHMovedAfter = wRhA;
        this.blackRookAMovedAfter = bRaA;
        this.blackRookHMovedAfter = bRhA;
    }

    /**
     * Gibt die SAN-Notation des Zugs zurück.
     *
     * @return SAN-Zeichenkette (z. B. "Nf3", "e4", "O-O")
     */
    public String getSan() {
        return san;
    }
}
