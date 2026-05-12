package view;

import javax.swing.*;

import controller.ChessGameController;
import controller.InputController;
import controller.MoveController;
import model.ChessGame;
import model.Piece;

import java.awt.*;

/**
 * GUI-Komponente für das Schachbrett (8×8 Felder).
 * <p>
 * Zeigt den aktuellen Spielzustand an, verarbeitet Mausinteraktionen und koordiniert mit
 * {@link MoveController} und {@link InputController} die Ausführung und Anzeige von Zügen.
 */
public class BoardPanel extends JPanel {
	private static final long serialVersionUID = 4580928221849524115L;
	public static final int SIZE = 8;

	private final SquarePanel[][] squares = new SquarePanel[SIZE][SIZE];
	private final ChessGame game;
	private final JLabel turnLabel;
	private final JLabel checkLabel;
	private final GhostGlassPane ghostPane;

	private final MoveController moveController;
	private final InputController inputController;

	private boolean gameOver = false;

	private int selectedRow = -1;
	private int selectedCol = -1;

	private int dragFromRow = -1;
	private int dragFromCol = -1;

	private Image ghostImage;

	private int lastFromRow = -1, lastFromCol = -1;
	private int lastToRow = -1, lastToCol = -1;

	/**
	 * Erstellt das Schachbrett und initialisiert die Spielinteraktion.
	 *
	 * @param turnLabel            Label zur Anzeige des Spielers am Zug
	 * @param checkLabel           Label zur Anzeige von "Schach"
	 * @param gui                  Referenz auf das Hauptfenster
	 * @param ghostPane            Overlay für Drag-and-Drop
	 * @param chessGameController  Controller für Spiellogik und Aktionen
	 */
	public BoardPanel(JLabel turnLabel, JLabel checkLabel, ChessGUI gui, GhostGlassPane ghostPane,
			ChessGameController chessGameController) {
		this.game = chessGameController.getGame();
		this.turnLabel = turnLabel;
		this.checkLabel = checkLabel;
		this.ghostPane = ghostPane;
		this.moveController = new MoveController(game, gui, this);
		this.inputController = new InputController(this);

		setLayout(new GridLayout(SIZE, SIZE));
		initializeBoard();
		updateBoardFromGame();
		updateStatus();
	}

	/**
	 * Initialisiert alle Felder auf dem Schachbrett und registriert Mauslistener.
	 */
	private void initializeBoard() {
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				SquarePanel square = new SquarePanel(row, col);
				square.addMouseListener(inputController);
				square.addMouseMotionListener(inputController);
				squares[row][col] = square;
				add(square);
			}
		}
	}

	/** Aktualisiert die Anzeige des Bretts basierend auf dem aktuellen Spielzustand. */
	public void updateBoardFromGame() {
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				Piece piece = game.getPiece(row, col);
				if (piece != null) {
					setPiece(row, col, piece.getImageName());
				} else {
					clearPiece(row, col);
				}
			}
		}
	}

	/**
	 * Verarbeitet einen Klick auf ein Feld und koordiniert Auswahl, Abbruch oder Zug.
	 *
	 * @param row Zeile des geklickten Feldes
	 * @param col Spalte des geklickten Feldes
	 */
	public void handleClick(int row, int col) {
		if (gameOver)
			return;

		Piece clicked = game.getPiece(row, col);

		// 1) No source yet -> pick one up
	    if (selectedRow == -1 && clicked != null && game.isCurrentPlayersPiece(clicked)) {
	        selectedRow = row;
	        selectedCol  = col;
	        squares[row][col].setHighlighted(true);
	        highlightValidMoves(clicked, row, col);
	        updateStatus();
	        return;
	    }

	    // 2) Source already picked AND you clicked another of your own pieces -> re-select
	    if (selectedRow != -1
	     && clicked    != null
	     && game.isCurrentPlayersPiece(clicked)
	     && (row != selectedRow || col != selectedCol)) 
	    {
	        // clear old
	        squares[selectedRow][selectedCol].setHighlighted(false);
	        resetHighlighting();

	        // new selection
	        selectedRow = row;
	        selectedCol = col;
	        squares[row][col].setHighlighted(true);
	        highlightValidMoves(clicked, row, col);
	        updateStatus();
	        return;
	    }

		// 3) Clicked the same square -> deselect
		if (row == selectedRow && col == selectedCol) {
			resetHighlighting();
			selectedRow = selectedCol = -1;
			return;
		}

		// 4) Otherwise, if a source is selected, try to move

		if (selectedRow != -1) {
			moveController.handleMove(selectedRow, selectedCol, row, col);
			resetHighlighting();
			updateBoardFromGame();
			updateStatus();
			selectedRow = selectedCol = -1;
		}
	}

	/**
	 * Hebt alle gültigen Züge für die aktuell ausgewählte Figur hervor.
	 */
	public void highlightValidMoves(Piece piece, int fromRow, int fromCol) {
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				boolean legal = game.isLegalMove(fromRow, fromCol, row, col);
				squares[row][col].setLegalIndicator(legal);
			}
		}
	}

	/** Entfernt alle Markierungen und Hervorhebungen vom Brett. */
	public void resetHighlighting() {
		for (int r = 0; r < SIZE; r++)
			for (int c = 0; c < SIZE; c++)
				squares[r][c].setLegalIndicator(false);

		if (selectedRow >= 0 && selectedCol >= 0)
			squares[selectedRow][selectedCol].setHighlighted(false);
	}

	/**
	 * Hebt den zuletzt ausgeführten Zug farblich hervor.
	 */
	public void markLastMove(int fromRow, int fromCol, int toRow, int toCol) {
		if (lastFromRow >= 0) {
			squares[lastFromRow][lastFromCol].setLastMoveHighlight(false);
			squares[lastToRow][lastToCol].setLastMoveHighlight(false);
		}
		lastFromRow = fromRow;
		lastFromCol = fromCol;
		lastToRow = toRow;
		lastToCol = toCol;
		squares[fromRow][fromCol].setLastMoveHighlight(true);
		squares[toRow][toCol].setLastMoveHighlight(true);
	}

	/** Entfernt die Hervorhebung des letzten Zugs. */
	public void clearLastMoveHighlights() {
		if (lastFromRow >= 0) {
			squares[lastFromRow][lastFromCol].setLastMoveHighlight(false);
			squares[lastToRow][lastToCol].setLastMoveHighlight(false);
			lastFromRow = lastFromCol = lastToRow = lastToCol = -1;
		}
	}

	/**
	 * Zeigt eine Figur an einem bestimmten Feld an.
	 */
	public void setPiece(int row, int col, String imageName) {
		java.net.URL imageUrl = getClass().getResource("/resources/" + imageName);
		if (imageUrl != null) {
			ImageIcon icon = new ImageIcon(imageUrl);
			squares[row][col].setPiece(icon);
		}
	}

	/**
	 * Entfernt die Figur vom angegebenen Feld.
	 */
	public void clearPiece(int row, int col) {
		squares[row][col].clearPiece();
	}

	/**
	 * Aktualisiert die Statusanzeigen (Spieler am Zug, Schach, Schachmatt).
	 */
	private void updateStatus() {
		boolean whiteToMove = game.isWhiteToMove();
		boolean inCheck = game.isKingInCheck(whiteToMove);

		turnLabel.setText(whiteToMove ? "Weiß ist am Zug" : "Schwarz ist am Zug");
		checkLabel.setText(inCheck ? (whiteToMove ? "Weiß" : "Schwarz") + " ist im Schach!" : "");

		if (game.isCheckmate()) {
			gameOver = true;
			String winner = game.isWhiteToMove() ? "Schwarz" : "Weiß";
			turnLabel.setText("Schachmatt! " + winner + " gewinnt.");
			checkLabel.setText("");
		}
	}

	/** Aktualisiert die Brettanzeige und den Status vollständig. */
	public void refresh() {
		this.updateBoardFromGame();
		this.gameOver = game.isCheckmate();
		this.updateStatus();
		this.repaint();
	}

	/**
	 * Startet den Drag-Vorgang (Speichert Ursprungsfeld).
	 */
	public void startDrag(int row, int col) {
		if (moveController.startDrag(row, col)) {
			dragFromRow = row;
			dragFromCol = col;
		}
	}

	/**
	 * Beendet den Drag-Vorgang und führt den Zug aus.
	 */
	public void endDrag(int toRow, int toCol) {
		if (dragFromRow == -1 || dragFromCol == -1)
			return;
		moveController.endDrag(dragFromRow, dragFromCol, toRow, toCol);
		squares[selectedRow][selectedCol].setHighlighted(false);
		dragFromRow = dragFromCol = -1;
		selectedRow = selectedCol = -1;
	}

	/**
	 * Hebt ein einzelnes Feld als ausgewählt hervor.
	 */
	public void markSelection(int row, int col) {
		selectedRow = row;
		selectedCol = col;
		squares[row][col].setHighlighted(true);
	}

	// ----------------------------
	// Getters / Setters
	// ----------------------------

	public ImageIcon getSquareIcon(int row, int col) {
		return squares[row][col].getIcon();
	}

	public void clearSquareIcon(int row, int col) {
		squares[row][col].clearPiece();
	}

	public GhostGlassPane getGhostPane() {
		return ghostPane;
	}

	public Image getGhostImage() {
		return ghostImage;
	}

	public void setGhostImage(Image img) {
		this.ghostImage = img;
		ghostPane.setImage(img);
	}

	public void clearGhost() {
		ghostPane.clear();
		ghostImage = null;
	}
}
