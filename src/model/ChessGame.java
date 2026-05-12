package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

import utils.PGNNotation;

/**
 * Repräsentiert den logischen Zustand eines Schachspiels inklusive Spielregeln,
 * Zugvalidierung, Rückgängig-/Wiederherstellen-Funktionalität, Rochaderechte
 * und Partienotation (PGN).
 */
public class ChessGame {
	public static final int SIZE = 8;
	private Piece[][] board;
	private boolean whiteToMove = true;

	private final Stack<Move> undoStack = new Stack<>();
	private final Stack<Move> redoStack = new Stack<>();
	private int moveNumber = 0;

	private float p1Score = 0;
	private float p2Score = 0;
	
	private String whitePlayer = "?";
	private String blackPlayer = "?";

	private final List<String> pgnHistory = new ArrayList<>();

	// Rochaderechte
	private boolean whiteKingMoved = false;
	private boolean blackKingMoved = false;
	private boolean whiteRookAMoved = false;
	private boolean whiteRookHMoved = false;
	private boolean blackRookAMoved = false;
	private boolean blackRookHMoved = false;

	/**
	 * Konstruktor. Initialisiert das Spielfeld mit der Startaufstellung.
	 */
	public ChessGame() {
		setupInitialPosition();
	}

	// Setzt initiale Positionen von den Figuren in dem Brett
	private void setupInitialPosition() {
		board = new Piece[SIZE][SIZE];
		// Bauern
		for (int col = 0; col < SIZE; col++) {
			board[1][col] = new Pawn(false);
			board[6][col] = new Pawn(true);
		}
		// Türme
		board[0][0] = new Rook(false);
		board[0][7] = new Rook(false);
		board[7][0] = new Rook(true);
		board[7][7] = new Rook(true);
		// Springer
		board[0][1] = new Knight(false);
		board[0][6] = new Knight(false);
		board[7][1] = new Knight(true);
		board[7][6] = new Knight(true);
		// Läufer
		board[0][2] = new Bishop(false);
		board[0][5] = new Bishop(false);
		board[7][2] = new Bishop(true);
		board[7][5] = new Bishop(true);
		// Damen
		board[0][3] = new Queen(false);
		board[7][3] = new Queen(true);
		// Könige
		board[0][4] = new King(false);
		board[7][4] = new King(true);
	}

	/**
	 * Bewegt eine Figur, prüft die Gültigkeit, behandelt Rochade, und speichert den
	 * Zug im Undo-Stack.
	 *
	 * @param fromRow Startzeile
	 * @param fromCol Startspalte
	 * @param toRow   Zielzeile
	 * @param toCol   Zielspalte
	 */
	public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
		Piece moving = board[fromRow][fromCol];
		Piece captured = board[toRow][toCol];

		// Prüfe, ob der Zug eine Rochade ist
		boolean castle = moving instanceof King && fromRow == toRow && Math.abs(toCol - fromCol) == 2;

		// Nur ausführen, wenn Figur existiert und der Zug für sie gültig ist
		if (moving != null && moving.isValidMove(fromRow, fromCol, toRow, toCol, board, this)) {

			// 1) Zustand der Rochaderechte VOR dem Zug speichern
			boolean wkB = whiteKingMoved;
			boolean bkB = blackKingMoved;
			boolean wRaB = whiteRookAMoved;
			boolean wRhB = whiteRookHMoved;
			boolean bRaB = blackRookAMoved;
			boolean bRhB = blackRookHMoved;

			// 2) Rochaderechte AKTUALISIEREN, falls König oder Turm gezogen wurde
			if (moving instanceof King) {
				if (moving.isWhite())
					whiteKingMoved = true;
				else
					blackKingMoved = true;
			}
			if (moving instanceof Rook) {
				if (fromRow == 7 && fromCol == 0)
					whiteRookAMoved = true;
				if (fromRow == 7 && fromCol == 7)
					whiteRookHMoved = true;
				if (fromRow == 0 && fromCol == 0)
					blackRookAMoved = true;
				if (fromRow == 0 && fromCol == 7)
					blackRookHMoved = true;
			}

			// 3) Zustand der Rochaderechte NACH dem Zug speichern
			boolean wkA = whiteKingMoved;
			boolean bkA = blackKingMoved;
			boolean wRaA = whiteRookAMoved;
			boolean wRhA = whiteRookHMoved;
			boolean bRaA = blackRookAMoved;
			boolean bRhA = blackRookHMoved;

			// 4) SAN-Notation (Standard Algebraic Notation) berechnen
			String san = PGNNotation.toSAN(this, fromRow, fromCol, toRow, toCol);

			// 5) Figur bewegen
			board[toRow][toCol] = moving;
			board[fromRow][fromCol] = null;

			// 6) Wenn Rochade: Turm verschieben und Koordinaten speichern
			int rfr = -1, rfc = -1, rtr = -1, rtc = -1;
			if (castle) {
				boolean kingSide = toCol > fromCol;
				rfr = toRow;
				rfc = kingSide ? 7 : 0;
				rtr = toRow;
				rtc = kingSide ? toCol - 1 : toCol + 1;
				Piece rook = board[rfr][rfc];
				board[rtr][rtc] = rook;
				board[rfr][rfc] = null;
			}

			// 7) Move-Objekt erzeugen, mit vollständigem Kontext, und zur Undo-Historie
			// hinzufügen
			Move m = new Move(fromRow, fromCol, toRow, toCol, moving, captured, san, castle, rfr, rfc, rtr, rtc,
					// Rochaderechte vor dem Zug
					wkB, bkB, wRaB, wRhB, bRaB, bRhB,
					// Rochaderechte nach dem Zug
					wkA, bkA, wRaA, wRhA, bRaA, bRhA);

			// Zug zur Undo-Historie hinzufügen und Redo-Verlauf löschen
			undoStack.push(m);
			redoStack.clear();
			pgnHistory.add(san);
		}
	}

	/**
	 * Prüft, ob die Figur dem Spieler am Zug gehört.
	 */
	public boolean isCurrentPlayersPiece(Piece piece) {
		return piece != null && piece.isWhite() == whiteToMove;
	}

	/**
	 * Wechselt den Spieler (weiß <-> schwarz).
	 */
	public void switchPlayer() {
		whiteToMove = !whiteToMove;
	}

	/**
	 * Prüft, ob ein Zug legal ist inkl. Rochade und Schachprüfung.
	 */
	public boolean isKingInCheck(boolean whiteKing) {
		int kingRow = -1;
		int kingCol = -1;

		// Position des Königs suchen
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				Piece piece = board[row][col];
				if (piece instanceof King && piece.isWhite() == whiteKing) {
					kingRow = row;
					kingCol = col;
				}
			}
		}

		if (kingRow == -1)
			return false; // König nicht gefunden (sollte nicht passieren)

		// Prüfen, ob eine gegnerische Figur den König bedrohen kann
		for (int row = 0; row < SIZE; row++) {
			for (int col = 0; col < SIZE; col++) {
				Piece attacker = board[row][col];
				if (attacker != null && attacker.isWhite() != whiteKing) {
					if (attacker.isValidMove(row, col, kingRow, kingCol, board, this)) {
						return true;
					}
				}
			}
		}

		return false;
	}

	/**
	 * Prüft, ob ein Zug legal ist inkl. Rochade und Schachprüfung.
	 */
	public boolean isLegalMove(int fromRow, int fromCol, int toRow, int toCol) {
		// Sonderfall: Rochade prüfen
		Piece king = board[fromRow][fromCol];
		if (king instanceof King && fromRow == toRow && Math.abs(toCol - fromCol) == 2) {
			boolean white = king.isWhite();
			boolean kingSide = (toCol > fromCol); // kurze oder lange Rochade

			// Prüfe, ob König oder der betroffene Turm bereits gezogen haben
			if ((white && whiteKingMoved) || (!white && blackKingMoved))
				return false;
			if (white && kingSide && whiteRookHMoved)
				return false;
			if (white && !kingSide && whiteRookAMoved)
				return false;
			if (!white && kingSide && blackRookHMoved)
				return false;
			if (!white && !kingSide && blackRookAMoved)
				return false;

			// Prüfe, ob Felder zwischen König und Turm leer sind
			int dir = kingSide ? +1 : -1;
			for (int c = fromCol + dir; c != (kingSide ? 7 : 0); c += dir) {
				if (board[fromRow][c] != null)
					return false;
			}

			// Rochade ist verboten, wenn:
			// 1. König aktuell im Schach steht
			if (isKingInCheck(white))
				return false;

			// 2. König durch ein bedrohtes Feld ziehen würde (Mitte)
			int midCol = fromCol + dir;
			board[fromRow][midCol] = king;
			board[fromRow][fromCol] = null;
			boolean midCheck = isKingInCheck(white);
			board[fromRow][fromCol] = king;
			board[fromRow][midCol] = null;
			if (midCheck)
				return false;

			// 3. König auf dem Zielfeld im Schach stehen würde
			board[toRow][toCol] = king;
			board[fromRow][fromCol] = null;
			boolean endCheck = isKingInCheck(white);
			board[fromRow][fromCol] = king;
			board[toRow][toCol] = null;
			if (endCheck)
				return false;

			// Alle Bedingungen für Rochade erfüllt
			return true;
		}

		// Normale Züge:
		Piece moving = board[fromRow][fromCol];
		if (moving == null)
			return false;

		// Nur Spieler mit eigener Figur dürfen ziehen
		if (moving.isWhite() != whiteToMove)
			return false;

		// Validierungsfehler: Dieser Block scheint hier irrtümlich verschoben,
		// da er tatsächlich Turm bewegt (sollte eigentlich nicht hier sein)
		if (moving instanceof King && fromRow == toRow && Math.abs(toCol - fromCol) == 2) {
			boolean kingSide = toCol > fromCol;
			int rookFromCol = kingSide ? 7 : 0;
			int rookToCol = kingSide ? toCol - 1 : toCol + 1;
			Piece rook = board[toRow][rookFromCol];
			board[toRow][rookToCol] = rook;
			board[toRow][rookFromCol] = null;
			// Anmerkung: Dieser Block verändert Board-Zustand unabsichtlich
			// Sollte entfernt oder in movePiece() verschoben werden
		}

		// Prüfe zugregelgemäße Bewegung der Figur selbst
		if (!moving.isValidMove(fromRow, fromCol, toRow, toCol, board, this))
			return false;

		// Probezug: Figur temporär bewegen
		Piece target = board[toRow][toCol];
		board[toRow][toCol] = moving;
		board[fromRow][fromCol] = null;

		// Ist der eigene König nach dem Zug im Schach?
		boolean kingStillInCheck = isKingInCheck(whiteToMove);

		// Ursprungszustand wiederherstellen
		board[fromRow][fromCol] = moving;
		board[toRow][toCol] = target;

		// Zug ist legal, wenn man sich nicht selbst ins Schach bringt
		return !kingStillInCheck;
	}

	/**
	 * Prüft, ob ein Spieler überhaupt noch legale Züge hat.
	 */
	public boolean hasAnyLegalMove(boolean white) {
		for (int fromRow = 0; fromRow < SIZE; fromRow++) {
			for (int fromCol = 0; fromCol < SIZE; fromCol++) {
				Piece piece = board[fromRow][fromCol];
				if (piece != null && piece.isWhite() == white) {
					for (int toRow = 0; toRow < SIZE; toRow++) {
						for (int toCol = 0; toCol < SIZE; toCol++) {
							if (piece.isValidMove(fromRow, fromCol, toRow, toCol, board, this)) {
								// Prüfen, ob der Zug den König im Schach lässt
								Piece target = board[toRow][toCol];
								board[toRow][toCol] = piece;
								board[fromRow][fromCol] = null;
								boolean inCheck = isKingInCheck(white);
								board[fromRow][fromCol] = piece;
								board[toRow][toCol] = target;

								if (!inCheck) {
									return true;
								}
							}
						}
					}
				}
			}
		}
		return false;
	}

	/**
	 * Gibt true zurück, wenn der aktuelle Spieler matt ist.
	 */
	public boolean isCheckmate() {
		boolean currentPlayer = isWhiteToMove();
		return isKingInCheck(currentPlayer) && !hasAnyLegalMove(currentPlayer);
	}

	/**
	 * Gibt true zurück, wenn Patt vorliegt.
	 */
	public boolean isStalemate() {
		return !isKingInCheck(isWhiteToMove()) && !hasAnyLegalMove(isWhiteToMove());
	}

	/**
	 * Macht den letzten Zug rückgängig.
	 *
	 * @return true, wenn ein Zug rückgängig gemacht wurde
	 */
	public boolean undo() {
		if (undoStack.isEmpty())
			return false;

		Move m = undoStack.pop();

		// Score ggf. korrigieren bei zuvorem Checkmate
		if (isCheckmate()) {
			if (isWhiteToMove()) {
				setP2Score(p2Score - 1);
			} else {
				setP1Score(p1Score - 1);
			}
		}

		// Figuren zurücksetzen
		board[m.fromRow][m.fromCol] = m.movedPiece;
		board[m.toRow][m.toCol] = m.capturedPiece;

		// Rochade rückgängig machen
		if (m.isCastle) {
			board[m.rookFromRow][m.rookFromCol] = board[m.rookToRow][m.rookToCol];
			board[m.rookToRow][m.rookToCol] = null;
		}

		// Rochaderechte wiederherstellen
		whiteKingMoved = m.whiteKingMovedBefore;
		blackKingMoved = m.blackKingMovedBefore;
		whiteRookAMoved = m.whiteRookAMovedBefore;
		whiteRookHMoved = m.whiteRookHMovedBefore;
		blackRookAMoved = m.blackRookAMovedBefore;
		blackRookHMoved = m.blackRookHMovedBefore;

		// Historie aktualisieren
		redoStack.push(m);
		pgnHistory.remove(pgnHistory.size() - 1);

		// Spieler zurückwechseln
		whiteToMove = !whiteToMove;

		return true;
	}

	/**
	 * Wiederholt den letzten rückgängig gemachten Zug.
	 *
	 * @return true, wenn ein Zug wiederholt wurde
	 */
	public boolean redo() {
		if (redoStack.isEmpty())
			return false;

		Move m = redoStack.pop();

		// Zug wiederholen
		board[m.toRow][m.toCol] = m.movedPiece;
		board[m.fromRow][m.fromCol] = null;

		// Rochade erneut ausführen
		if (m.isCastle) {
			board[m.rookToRow][m.rookToCol] = board[m.rookFromRow][m.rookFromCol];
			board[m.rookFromRow][m.rookFromCol] = null;
		}

		// Rochaderechte auf Zustand nach dem Zug setzen
		whiteKingMoved     = m.whiteKingMovedAfter;
		blackKingMoved     = m.blackKingMovedAfter;
		whiteRookAMoved    = m.whiteRookAMovedAfter;
		whiteRookHMoved    = m.whiteRookHMovedAfter;
		blackRookAMoved    = m.blackRookAMovedAfter;
		blackRookHMoved    = m.blackRookHMovedAfter;

		// Zug zur Undo-Historie hinzufügen und PGN ergänzen
		undoStack.push(m);
		pgnHistory.add(m.getSan());

		// Spieler wechseln
		whiteToMove = !whiteToMove;

		// Punktestand ggf. anpassen bei erneutem Checkmate
		if (isCheckmate()) {
			if (isWhiteToMove()) {
				setP2Score(p2Score + 1);
			} else {
				setP1Score(p1Score + 1);
			}
		}

		return true;
	}

	/**
	 * Gibt den letzten gespielten Zug zurück, oder null wenn keiner.
	 */
	public Move peekLastMove() {
		return undoStack.isEmpty() ? null : undoStack.peek();
	}

	/**
	 * Prüft, ob der König rochieren darf. Voraussetzung: horizontaler 2-Felder-Zug
	 * in Grundreihe.
	 *
	 * @param white true, wenn Weiß
	 * @param fr    Ausgangsreihe
	 * @param fc    Ausgangsspalte
	 * @param tr    Zielreihe
	 * @param tc    Zielspalte
	 * @return true, wenn Rochade erlaubt ist
	 */
	public boolean canCastle(boolean white, int fr, int fc, int tr, int tc) {
		// 1) Rochade muss horizontal auf derselben Reihe mit zwei Feldern Abstand erfolgen
		if (fr != tr || Math.abs(tc - fc) != 2)
			return false;

		// 2) Überprüfe, ob König und zugehöriger Turm noch nicht gezogen haben
		if (white) {
			if (whiteKingMoved)
				return false;
			boolean kingSide = tc > fc;
			if (kingSide ? whiteRookHMoved : whiteRookAMoved)
				return false;
		} else {
			if (blackKingMoved)
				return false;
			boolean kingSide = tc > fc;
			if (kingSide ? blackRookHMoved : blackRookAMoved)
				return false;
		}

		// 3) Zwischenfelder müssen frei sein
		int dir = (tc > fc ? +1 : -1);
		for (int c = fc + dir; c != (dir > 0 ? 7 : 0); c += dir) {
			if (board[fr][c] != null)
				return false;
		}

		// 4) König darf nicht im, durch oder ins Schach ziehen
		if (isKingInCheck(white))
			return false;

		// Zwischenfeld prüfen
		board[fr][fc] = null;
		board[fr][fc + dir] = new King(white);
		boolean throughCheck = isKingInCheck(white);
		board[fr][fc + dir] = null;
		board[fr][fc] = new King(white);
		if (throughCheck)
			return false;

		// Zielfeld prüfen
		board[fr][tc] = new King(white);
		board[fr][fc] = null;
		boolean intoCheck = isKingInCheck(white);
		board[fr][fc] = new King(white);
		board[fr][tc] = null;
		if (intoCheck)
			return false;

		return true;
	}


	/**
	 * Setzt das Spiel komplett zurück: Position, Züge, Punkte etc.
	 */
	public void reset() {
		// Figuren neu platzieren
		setupInitialPosition();

		// Züge und Historie zurücksetzen
		undoStack.clear();
		redoStack.clear();
		pgnHistory.clear();

		// Rochaderechte zurücksetzen
		whiteKingMoved = blackKingMoved = false;
		whiteRookAMoved = whiteRookHMoved = false;
		blackRookAMoved = blackRookHMoved = false;

		// Spieler und Zugzähler zurücksetzen
		whiteToMove = true;
		moveNumber = 1;
	}

	/**
	 * Führt einen Zug basierend auf seiner SAN-Notation aus.
	 *
	 * @param san Zug in Standard Algebraic Notation (z. B. "Nf3")
	 * @return true, wenn der Zug erfolgreich durchgeführt wurde
	 */
	public boolean moveBySAN(String san) {
		for (int r = 0; r < SIZE; r++) {
			for (int c = 0; c < SIZE; c++) {
				Piece p = board[r][c];
				if (p != null && p.isWhite() == whiteToMove) {
					for (int tr = 0; tr < SIZE; tr++) {
						for (int tc = 0; tc < SIZE; tc++) {
							if (isLegalMove(r, c, tr, tc)) {
								if (PGNNotation.toSAN(this, r, c, tr, tc).equals(san)) {
									movePiece(r, c, tr, tc);
									switchPlayer();
									if (whiteToMove)
										incrementMoveNumber();
									return true;
								}
							}
						}
					}
				}
			}
		}
		return false;
	}

	// ----------------------------
	// Getters / Setters
	// ----------------------------

	public Piece getPiece(int row, int col) {
		return board[row][col];
	}

	public Piece[][] getBoard() {
		return board;
	}

	public void setBoard(Piece[][] board) {
		this.board = board;
	}

	public boolean isWhiteToMove() {
		return whiteToMove;
	}

	public void setWhiteToMove(boolean whiteToMove) {
		this.whiteToMove = whiteToMove;
	}

	public float getP1Score() {
		return this.p1Score;
	}

	public void setP1Score(float score) {
		this.p1Score = score;
	}

	public float getP2Score() {
		return this.p2Score;
	}

	public void setP2Score(float score) {
		this.p2Score = score;
	}

	public String getScoreString() {
		return String.valueOf(p1Score) + "-" + String.valueOf(p2Score);
	}

	public List<String> getPgnHistory() {
		return Collections.unmodifiableList(pgnHistory);
	}

	public int getMoveNumber() {
		return moveNumber;
	}

	public void incrementMoveNumber() {
		moveNumber++;
	}

	public void setWhitePlayer(String name) {
	    this.whitePlayer = name;
	}

	public void setBlackPlayer(String name) {
	    this.blackPlayer = name;
	}

	public String getWhitePlayer() {
	    return whitePlayer;
	}

	public String getBlackPlayer() {
	    return blackPlayer;
	}


}
