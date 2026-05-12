package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import model.ChessGame;

/**
 * Dienstklasse für Ein- und Ausgabe von Schachspielen im PGN-ähnlichen Format.
 * <p>
 * Speichert und lädt Züge und Spielstand über {@link ChessGame}, wobei die Züge
 * in SAN (Standard Algebraic Notation) gespeichert werden.
 */
public class ChessGameIO {

	/**
	 * Speichert ein {@link ChessGame} inklusive PGN-Header und Zügen in eine Datei.
	 *
	 * @param game Das Spielmodell
	 * @param file Die Zieldatei (.pgn)
	 * @throws IOException bei Schreibfehlern
	 */
	public static void saveGame(ChessGame game, File file) throws IOException {
		try (BufferedWriter out = new BufferedWriter(new FileWriter(file))) {
			// 1) PGN Header schreiben ( Playernamen später dynamisch setzen)
			out.write("[Event \"Friendly Match\"]\n");
			out.write("[Site \"Local\"]\n");
			out.write("[Date \"" + LocalDate.now() + "\"]\n");
			out.write("[Round \"1\"]\n");
			out.write("[White \"" + game.getWhitePlayer() + "\"]\n");
			out.write("[Black \"" + game.getBlackPlayer() + "\"]\n");
			out.write("[Result \"?\"]\n");
			// score is non-standard should be replaced with result later.
			// Not doable now since getScoreString not capable of handling the format

			out.write("Score: " + game.getScoreString() + "\n");
			out.write("\n");

			// 2) Züge schreiben
			List<String> san = game.getPgnHistory();
			for (int i = 0; i < san.size(); i++) {
				if (i % 2 == 0) {
					out.write((i / 2 + 1) + ". ");
				}
				out.write(san.get(i) + " ");
			}
		}
	}

	/**
	 * Lädt ein Spiel aus einer Datei und spielt es Schritt für Schritt neu ab.
	 * <p>
	 * - Liest und speichert Score-Zeile (falls vorhanden). <br>
	 * - Setzt das übergebene Spiel zurück. <br>
	 * - Führt jeden Zug aus der Datei via {@code moveBySAN(...)} aus.
	 *
	 * @param game Das Zielspielmodell
	 * @param file Eingabedatei im PGN-ähnlichen Format
	 * @return Liste der geladenen Header-Zeilen (optional)
	 * @throws IOException bei Lesefehlern oder unerwartetem Format
	 */
	public static List<String> loadGame(ChessGame game, File file) throws IOException {
		// 1) Parse *without* touching `game`
		Parsed parsed = parseFile(file); // players, score, moves, tags

		// 2) Validate by replaying on a fresh sandbox
		ChessGame sandbox = new ChessGame();
		if (parsed.whiteName != null)
			sandbox.setWhitePlayer(parsed.whiteName);
		if (parsed.blackName != null)
			sandbox.setBlackPlayer(parsed.blackName);
		if (parsed.score != null) {
			sandbox.setP1Score(parsed.score.p1);
			sandbox.setP2Score(parsed.score.p2);
		}
		for (String san : parsed.moves) {
			if (!sandbox.moveBySAN(san)) {
				throw new IOException("Fehler beim Ausführen des SAN-Zugs: " + san);
			}
		}

		// 3) Only now mutate the real game (all-or-nothing)
		game.reset();
		if (parsed.whiteName != null)
			game.setWhitePlayer(parsed.whiteName);
		if (parsed.blackName != null)
			game.setBlackPlayer(parsed.blackName);
		if (parsed.score != null) {
			game.setP1Score(parsed.score.p1);
			game.setP2Score(parsed.score.p2);
		}
		for (String san : parsed.moves) {
			if (!game.moveBySAN(san)) { // should not happen after validation
				throw new IOException("Interner Fehler: Validierter Zug fehlgeschlagen: " + san);
			}
		}

		return parsed.tags;
	}

	private static Parsed parseFile(File file) throws IOException {
		List<String> tags = new ArrayList<>();
		List<String> moves = new ArrayList<>();
		String white = null, black = null;
		Score score = null;
		boolean inMoves = false;

		try (BufferedReader in = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = in.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty()) {
					inMoves = true;
					continue;
				}

				// Collect but DO NOT mutate the game here
				if (line.startsWith("[White "))
					white = extractTagValue(line);
				else if (line.startsWith("[Black "))
					black = extractTagValue(line);

				if (line.startsWith("Score:")) {
					String s = line.substring("Score:".length()).trim();
					String[] parts = s.split("-");
					if (parts.length != 2)
						throw new IOException("Ungültige Score-Zeile: " + line);
					try {
						float p1 = Float.parseFloat(parts[0].trim());
						float p2 = Float.parseFloat(parts[1].trim());
						if ((p1 * 2) % 1 != 0 || (p2 * 2) % 1 != 0)
							throw new IOException("Score-Werte müssen in 0.5-Schritten sein: " + s);
						score = new Score(p1, p2);
					} catch (NumberFormatException e) {
						throw new IOException("Ungültiges Score-Format: " + s, e);
					}
					continue;
				}

				if (!inMoves) {
					tags.add(line);
				} else {
					for (String tok : line.split("\\s+")) {
						if (tok.matches("\\d+\\.|\\d+\\.\\.\\."))
							continue; // "1." or "1..."
						if (tok.matches("1-0|0-1|1/2-1/2|\\*"))
							continue;
						tok = stripAnnotations(tok); // e.g. remove "+", "#", "!", "?", NAGs like $1, and comments
						if (!tok.isEmpty())
							moves.add(tok);
					}
				}
			}
		}

		if (moves.isEmpty())
			throw new IOException("Keine Züge im erwarteten Format gefunden.");
		return new Parsed(tags, moves, white, black, score);
	}

	private static String stripAnnotations(String san) {
		// Very simple cleaner: remove trailing check/mate and NAG symbols
		san = san.replaceAll("[+#!?]+$", "");
		san = san.replaceAll("\\$\\d+", ""); // remove NAGs like $1
		san = san.replaceAll("\\{.*?\\}", ""); // strip {comments} if present in-line
		return san.trim();
	}

	private static final class Parsed {
		final List<String> tags;
		final List<String> moves;
		final String whiteName, blackName;
		final Score score;

		Parsed(List<String> tags, List<String> moves, String w, String b, Score s) {
			this.tags = tags;
			this.moves = moves;
			this.whiteName = w;
			this.blackName = b;
			this.score = s;
		}
	}

	private static final class Score {
		final float p1, p2;

		Score(float p1, float p2) {
			this.p1 = p1;
			this.p2 = p2;
		}
	}

	/**
	 * Extrahiert den Wert eines PGN-Header-Tags.
	 * <p>
	 * Beispielsweise wird aus {@code [White "Alice"]} der Name {@code "Alice"}
	 * extrahiert. Diese Methode geht davon aus, dass der Wert in doppelten
	 * Anführungszeichen steht.
	 *
	 * @param line Die Zeile mit einem PGN-Tag, z. B. {@code [White "Alice"]}
	 * @return Der extrahierte Tag-Wert ohne Anführungszeichen, oder {@code "?"},
	 *         falls ungültig.
	 */
	private static String extractTagValue(String line) {
		int start = line.indexOf("\"") + 1;
		int end = line.lastIndexOf("\"");
		return (start >= 0 && end >= start) ? line.substring(start, end) : "?";
	}

}
