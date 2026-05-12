package utils;

import model.*;

/**
 * Dienstklasse zur Erzeugung und Interpretation von PGN (SAN)-Notation für Schachzüge.
 * <p>
 * Alle Methoden sind {@code static} und verändern keine Objekte.
 */
public final class PGNNotation {

	/**
	 * Gibt die SAN-Notation (Standard Algebraic Notation) für den gegebenen Zug zurück.
	 *
	 * @param game    Das aktuelle Spiel (für Kontext wie Brett, Züge, Schachstatus)
	 * @param fromRow Ausgangsreihe (0–7)
	 * @param fromCol Ausgangsspalte (0–7)
	 * @param toRow   Zielreihe (0–7)
	 * @param toCol   Zielspalte (0–7)
	 * @return Eine Zeichenkette in PGN-Syntax (z. B. "Nf3", "exd5", "O-O", "e8=Q+", ...)
	 */
	public static String toSAN(ChessGame game, int fromRow, int fromCol, int toRow, int toCol) {
		Piece piece = game.getBoard()[fromRow][fromCol];
		if (piece == null)
			return "";

		Piece captured = game.getBoard()[toRow][toCol];
		StringBuilder notation = new StringBuilder();

		// Rochade
		if (piece instanceof King && Math.abs(fromCol - toCol) == 2) {
			return toCol > fromCol ? "O-O" : "O-O-O";
		}

		// Symbol für Figur (außer Bauer)
		if (!(piece instanceof Pawn)) {
			notation.append(piece.getPGNSymbol());
		}

		// Unterscheidung gleicher Figuren falls nötig
		if (needsDisambiguation(game, fromRow, fromCol, toRow, toCol)) {
			if (hasMultiplePiecesOnFile(game, piece, fromCol)) {
				notation.append(8 - fromRow); // Reihenangabe (z. B. 2)
			} else {
				notation.append((char) ('a' + fromCol)); // Spaltenangabe (z. B. "e")
			}
		}

		// Schlagfall (mit "x")
		if (captured != null) {
			if (piece instanceof Pawn) {
				notation.append((char) ('a' + fromCol)); // z. B. "exd5"
			}
			notation.append('x');
		}

		// Zielangabe
		notation.append((char) ('a' + toCol));
		notation.append(8 - toRow);

		// Bauernumwandlung
		if (piece instanceof Pawn && (toRow == 0 || toRow == ChessGame.SIZE - 1)) {
			notation.append("=Q"); // Vereinfachung: immer zu Dame
		}

		// Schach oder Matt
		if (game.isCheckmate()) {
			notation.append('#');
		} else if (game.isKingInCheck(!game.isWhiteToMove())) {
			notation.append('+');
		}

		return notation.toString();
	}

	/**
	 * Gibt das {@link Piece} zurück, das gemäß der PGN-Zeichenkette als Umwandlung gewählt wurde.
	 *
	 * @param m    Der Move (mit SAN-Notation, z. B. "e8=Q")
	 * @param game Das Spiel (für Farbe)
	 * @return Die neue Figur (z. B. {@link Queen}, {@link Knight}, etc.)
	 */
	public static Piece promotionPiece(Move m, ChessGame game) {
		String san = m.getSan();
		char promo = 'Q'; // Standard: Dame
		int idx = san.indexOf('=');
		if (idx >= 0 && idx + 1 < san.length()) {
			promo = san.charAt(idx + 1);
		}
		boolean white = m.movedPiece.isWhite();
		return switch (promo) {
			case 'R' -> new Rook(white);
			case 'B' -> new Bishop(white);
			case 'N' -> new Knight(white);
			default -> new Queen(white);
		};
	}

	/**
	 * Hilfsmethode: Prüft, ob zwei (gleichartige) Figuren dieselben Zielkoordinaten erreichen könnten,
	 * sodass eine Unterscheidung nötig wird.
	 */
	private static boolean needsDisambiguation(ChessGame game, int fromRow, int fromCol, int toRow, int toCol) {
		Piece piece = game.getBoard()[fromRow][fromCol];
		if (piece == null || piece instanceof Pawn) return false;

		for (int r = 0; r < ChessGame.SIZE; r++) {
			for (int c = 0; c < ChessGame.SIZE; c++) {
				if (r == fromRow && c == fromCol) continue;
				Piece p = game.getBoard()[r][c];
				if (p != null
						&& p.getClass() == piece.getClass()
						&& p.isWhite() == piece.isWhite()
						&& p.isValidMove(r, c, toRow, toCol, game.getBoard(), game)) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Hilfsmethode: Prüft, ob es mehrere gleichartige Figuren auf derselben Spalte gibt.
	 */
	private static boolean hasMultiplePiecesOnFile(ChessGame game, Piece piece, int file) {
		int count = 0;
		for (int rank = 0; rank < ChessGame.SIZE; rank++) {
			Piece p = game.getBoard()[rank][file];
			if (p != null
					&& p.getClass() == piece.getClass()
					&& p.isWhite() == piece.isWhite()) {
				count++;
				if (count > 1) return true;
			}
		}
		return false;
	}
}
