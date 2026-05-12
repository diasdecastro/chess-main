package utils.tests;

import model.ChessGame;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.ChessGameIO;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChessGameIOTest {

    private File tempFile;
    private ChessGame game;

    @BeforeEach
    void setUp() throws IOException {
        tempFile = File.createTempFile("test_chess_game", ".pgn");
        game = new ChessGame();
        // Simuliere ein kurzes Spiel: 1. f4 e5 2. g4 Qh4#
        game.movePiece(6, 5, 4, 5); // f2 -> f4
        game.movePiece(1, 4, 3, 4); // e7 -> e5
        game.movePiece(6, 6, 4, 6); // g2 -> g4
        game.movePiece(0, 3, 4, 7); // Qd8 -> h4
        game.setP1Score(0.0f);
        game.setP2Score(1.0f);
    }

    @AfterEach
    void cleanUp() {
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    void testSaveAndLoadGame() throws IOException {
        ChessGameIO.saveGame(game, tempFile);
        ChessGame newGame = new ChessGame();

        List<String> tags = ChessGameIO.loadGame(newGame, tempFile);

        assertEquals(0.0f, newGame.getP1Score(), "Spieler 1 – Punktestand sollte korrekt geladen werden.");
        assertEquals(1.0f, newGame.getP2Score(), "Spieler 2 – Punktestand sollte korrekt geladen werden.");
        assertEquals(game.getPgnHistory(), newGame.getPgnHistory(), "PGN-Historie sollte nach dem Laden übereinstimmen.");
        assertEquals(7, tags.size(), "Es sollten 7 Header-Zeilen vorhanden sein.");
    }

    @Test
    void testScoreIsSavedAndLoadedCorrectly() throws IOException {
        game.setP1Score(1.5f);
        game.setP2Score(0.5f);

        ChessGameIO.saveGame(game, tempFile);

        ChessGame loadedGame = new ChessGame();
        ChessGameIO.loadGame(loadedGame, tempFile);

        assertEquals(1.5f, loadedGame.getP1Score(), "Spieler 1 – Punktestand sollte korrekt übernommen werden.");
        assertEquals(0.5f, loadedGame.getP2Score(), "Spieler 2 – Punktestand sollte korrekt übernommen werden.");
    }

    @Test
    void testInvalidScoreFormat_notAScore() {
        try (var writer = new java.io.FileWriter(tempFile)) {
            writer.write("Score: not-a-score\n\n1. f4 e5 2. g4 Qh4");
        } catch (IOException e) {
            fail("Fehler beim Schreiben der Testdatei");
        }

        ChessGame newGame = new ChessGame();
        assertThrows(IOException.class, () -> ChessGameIO.loadGame(newGame, tempFile),
                "Ungültiger Score-Text sollte IOException werfen.");
    }

    @Test
    void testInvalidScoreFormat_notHalfStep() {
        try (var writer = new java.io.FileWriter(tempFile)) {
            writer.write("Score: 0.3-0.7\n\n1. f4 e5 2. g4 Qh4");
        } catch (IOException e) {
            fail("Fehler beim Schreiben der Testdatei");
        }

        ChessGame newGame = new ChessGame();
        assertThrows(IOException.class, () -> ChessGameIO.loadGame(newGame, tempFile),
                "Score mit ungültiger Schrittweite sollte IOException werfen.");
    }

    @Test
    void testInvalidSANMove() {
        try (var writer = new java.io.FileWriter(tempFile)) {
            writer.write("Score: 0.0-0.0\n\n1. f4 e9"); // "e9" ist ungültig
        } catch (IOException e) {
            fail("Fehler beim Schreiben der Testdatei");
        }

        ChessGame newGame = new ChessGame();
        assertThrows(IOException.class, () -> ChessGameIO.loadGame(newGame, tempFile),
                "Ungültiger SAN-Zug sollte IOException werfen.");
    }
}
