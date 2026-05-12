package controller;

import model.*;
import utils.PGNNotation;
import view.*;

import javax.swing.*;

/**
 * Verantwortlich für das Ausführen von Zügen, das Beenden von Drag-and-Drop-Zügen,
 * sowie die Verarbeitung von Sonderfällen wie Umwandlung und Partieende.
 */
public class MoveController {
	private final ChessGame game;
	private final ChessGUI gui;
	private final BoardPanel board;

	/**
	 * Erstellt einen neuen MoveController.
	 *
	 * @param game  das Schachspielmodell
	 * @param gui   die GUI-Komponente
	 * @param board das visuelle Spielbrett
	 */
	public MoveController(ChessGame game, ChessGUI gui, BoardPanel board) {
		this.game = game;
		this.gui = gui;
		this.board = board;
	}

	/**
	 * Führt einen regulären Zug aus, prüft auf Partieende und verarbeitet eine mögliche Bauernumwandlung.
	 *
	 * @param fromRow Startreihe
	 * @param fromCol Startspalte
	 * @param toRow   Zielreihe
	 * @param toCol   Zielspalte
	 */
	public void handleMove(int fromRow, int fromCol, int toRow, int toCol) {
		if (!game.isLegalMove(fromRow, fromCol, toRow, toCol))
			return;

		game.movePiece(fromRow, fromCol, toRow, toCol);

		if (game.isWhiteToMove()) {
			game.incrementMoveNumber();
		}

		game.switchPlayer();

		if (game.isCheckmate()) {
			if (game.isWhiteToMove()) {
				game.setP2Score(game.getP2Score() + 1);
			} else {
				game.setP1Score(game.getP1Score() + 1);
			}
			gui.setPGNScore();
		} else if (game.isStalemate()) {
			game.setP1Score(game.getP1Score() + 0.5f);
			game.setP2Score(game.getP2Score() + 0.5f);
			gui.setPGNScore();
		}

		String moveNotation = PGNNotation.toSAN(game, fromRow, fromCol, toRow, toCol);

		// Bauernumwandlung
		if (game.getPiece(toRow, toCol) instanceof Pawn && (toRow == 0 || toRow == 7)) {
			moveNotation = handlePromotion(toRow, toCol, moveNotation);
		}

		gui.rebuildPGNMoves();
		board.markLastMove(fromRow, fromCol, toRow, toCol);
		board.updateBoardFromGame();
		board.resetHighlighting();
		board.refresh();
	}

	/**
	 * Initialisiert Drag für die ausgewählte Figur, falls erlaubt.
	 *
	 * @param row Zeile der Figur
	 * @param col Spalte der Figur
	 * @return true, wenn Drag erlaubt und begonnen wurde
	 */
	public boolean startDrag(int row, int col) {
		if (game.isCheckmate())
			return false;

		Piece piece = game.getPiece(row, col);
		if (piece != null && game.isCurrentPlayersPiece(piece)) {
			board.resetHighlighting();
			board.highlightValidMoves(piece, row, col);
			board.markSelection(row, col);

			ImageIcon icon = board.getSquareIcon(row, col);
			if (icon != null) {
				board.setGhostImage(icon.getImage());
			}
			board.clearSquareIcon(row, col);
			return true;
		}
		return false;
	}

	/**
	 * Beendet Drag-and-Drop-Zug und führt Zug aus. Behandelt auch Umwandlung und Partieende.
	 *
	 * @param fromRow Startreihe
	 * @param fromCol Startspalte
	 * @param toRow   Zielreihe
	 * @param toCol   Zielspalte
	 */
	public void endDrag(int fromRow, int fromCol, int toRow, int toCol) {
		if (!game.isLegalMove(fromRow, fromCol, toRow, toCol))
			return;

		game.movePiece(fromRow, fromCol, toRow, toCol);

		if (game.isWhiteToMove())
			game.incrementMoveNumber();

		game.switchPlayer();

		if (game.isCheckmate()) {
			if (game.isWhiteToMove()) {
				game.setP2Score(game.getP2Score() + 1);
			} else {
				game.setP1Score(game.getP1Score() + 1);
			}
			gui.setPGNScore();
		} else if (game.isStalemate()) {
			game.setP1Score(game.getP1Score() + 0.5f);
			game.setP2Score(game.getP2Score() + 0.5f);
			gui.setPGNScore();
		}

		String moveNotation = PGNNotation.toSAN(game, fromRow, fromCol, toRow, toCol);

		// Bauernumwandlung
		if (game.getPiece(toRow, toCol) instanceof Pawn && (toRow == 0 || toRow == 7)) {
			moveNotation = handlePromotion(toRow, toCol, moveNotation);
		}

		gui.rebuildPGNMoves();
		board.markLastMove(fromRow, fromCol, toRow, toCol);
		board.updateBoardFromGame();
		board.resetHighlighting();
		board.clearGhost();
		board.refresh();
	}

	/**
	 * Zeigt Dialog zur Bauernumwandlung und ersetzt die Figur entsprechend.
	 *
	 * @param row              Zielreihe
	 * @param col              Zielspalte
	 * @param currentNotation  aktuelle PGN-Notation
	 * @return aktualisierte PGN-Notation mit Umwandlungszeichen
	 */
	public String handlePromotion(int row, int col, String currentNotation) {
		int choice = getPromotionChoice();

		char promoChar = 'Q';
		switch (choice) {
			case 1 -> promoChar = 'R';
			case 2 -> promoChar = 'B';
			case 3 -> promoChar = 'N';
		}

		boolean isWhite = game.getPiece(row, col).isWhite();
		Piece newPiece = switch (promoChar) {
			case 'R' -> new Rook(isWhite);
			case 'B' -> new Bishop(isWhite);
			case 'N' -> new Knight(isWhite);
			default -> new Queen(isWhite);
		};

		game.getBoard()[row][col] = newPiece;
		return currentNotation.replace("=Q", "=" + promoChar);
	}

	/**
	 * Öffnet Dialog zur Auswahl der Umwandlungsfigur.
	 *
	 * @return 0 = Dame, 1 = Turm, 2 = Läufer, 3 = Springer
	 */
	protected int getPromotionChoice() {
		return JOptionPane.showOptionDialog(
			board, "Promote pawn to:", "Pawn Promotion",
			JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
			null, new String[] { "Queen", "Rook", "Bishop", "Knight" }, "Queen"
		);
	}
}
