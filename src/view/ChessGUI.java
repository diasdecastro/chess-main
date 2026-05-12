package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import javax.swing.*;

import controller.ChessGameController;

/**
 * Die Haupt-GUI für das Schachspiel.
 * <p>
 * Initialisiert das Spielfenster, Menüleiste, das Schachbrett mit Koordinaten,
 * Statusanzeigen (wer ist am Zug, Schach) und das PGN-Anzeige-/Steuerungsfeld.
 */
public class ChessGUI extends JFrame {
	private static final long serialVersionUID = 84145329073185332L;

	private final JLabel turnLabel;
	private final JLabel checkLabel;

	private final GhostGlassPane ghostPane;
	private final ChessGameController chessGameController;
	private final BoardPanel boardPanel;

	private final JTextArea pgnHeaderArea;
	private final JTextArea pgnMovesArea;

	/** Erstellt ein neues Schach-Fenster und initialisiert alle GUI-Komponenten. */
	public ChessGUI() {
		super("Schach");
		this.turnLabel = new JLabel(); // Anzeige: wer ist dran
		this.checkLabel = new JLabel(); // Anzeige: ob ein König im Schach ist

		this.ghostPane = new GhostGlassPane();
		this.chessGameController = new ChessGameController(this, turnLabel, checkLabel, ghostPane);
		this.boardPanel = chessGameController.getBoardPanel();

		this.pgnHeaderArea = new JTextArea();
		this.pgnMovesArea = new JTextArea();
		pgnHeaderArea.setEditable(false);
		pgnMovesArea.setEditable(false);

		setGlassPane(ghostPane);
		ghostPane.setVisible(true);

		JPanel mainPanel = new JPanel(new BorderLayout());

		JPanel boardContainer = new JPanel(new BorderLayout());

		boardContainer.add(createLetterLabels(), BorderLayout.NORTH);
		boardContainer.add(createLetterLabels(), BorderLayout.SOUTH);
		boardContainer.add(createNumberLabels(), BorderLayout.WEST);
		boardContainer.add(createNumberLabels(), BorderLayout.EAST);

		boardContainer.add(boardPanel, BorderLayout.CENTER);
		mainPanel.add(boardContainer, BorderLayout.CENTER);

		JPanel statusPanel = new JPanel();
		statusPanel.setLayout(new GridLayout(2, 1));
		statusPanel.add(turnLabel);
		statusPanel.add(checkLabel);
		turnLabel.setHorizontalAlignment(SwingConstants.CENTER);
		checkLabel.setHorizontalAlignment(SwingConstants.CENTER);
		mainPanel.add(statusPanel, BorderLayout.SOUTH);

		// Menüleiste
		JMenuBar menuBar = new JMenuBar();
		JMenu fileMenu = new JMenu("Datei");
		JMenuItem saveItem = new JMenuItem("Speichern");
		JMenuItem loadItem = new JMenuItem("Laden");
		JMenuItem setPlayerName = new JMenuItem("Spielernamen eingeben");

		saveItem.addActionListener(e -> {
			JFileChooser chooser = new JFileChooser();
			if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION)
				return;

			File file = normalizeSaveFile(chooser.getSelectedFile());
			if (file == null)
				return;

			try {
				chessGameController.handleSave(file);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		});
		loadItem.addActionListener(e -> {
			JFileChooser chooser = new JFileChooser();
			if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
				File file = chooser.getSelectedFile();
				chessGameController.handleLoad(file);
			}
		});
		setPlayerName.addActionListener(e -> {
			// Input field for Playernames
			String white = JOptionPane.showInputDialog("Name des weißen Spielers:");
			String black = JOptionPane.showInputDialog("Name des schwarzen Spielers:");
			chessGameController.setPlayerNames(white, black);
			setPGNScore();
		});

		fileMenu.add(saveItem);
		fileMenu.add(loadItem);
		fileMenu.add(setPlayerName);
		menuBar.add(fileMenu);

		setJMenuBar(menuBar);

		// PGN-Anzeige + Undo/Redo
		mainPanel.add(northPanel(), BorderLayout.NORTH);
		add(mainPanel);

		pack();
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
	}

	/** Setzt den PGN-Header (Score-Zeile). */
	public void setPGNScore() {
		// TODO: Method should be refactored so the name fits better to the
		// responsibilities.
		pgnHeaderArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		pgnHeaderArea.setBackground(new Color(245, 245, 245));
		pgnHeaderArea.setBorder(BorderFactory.createTitledBorder("PGN Header"));
		pgnHeaderArea.setLineWrap(true);
		pgnHeaderArea.setWrapStyleWord(true);

		String headers = 
				"[Event \"Friendly Match\"]\n"+ 
				"[Site \"Local\"]\n" + 
				"[Date \"" + LocalDate.now() + "\"]\n"+ 
				"[Round \"1\"]\n" + 
				"[White \"" + chessGameController.getWhitePlayerName()+ "\"]\n" + 
				"[Black \"" + chessGameController.getBlackPlayerName()+ "\"]\n" + 
				"[Result \"?\"]\n" + 
				
				"Score: " + chessGameController.getGameScore();

		pgnHeaderArea.setText(headers);
	}

	/** Baut die PGN-Zugliste im Textbereich neu auf. */
	public void rebuildPGNMoves() {

		pgnMovesArea.setText("");
		boolean white = true;
		int num = 1;
		for (String san : chessGameController.getGame().getPgnHistory()) {
			if (white) {
				pgnMovesArea.append(num + "." + san + " ");
			} else {
				pgnMovesArea.append(san + " ");
				num++;
			}
			white = !white;
		}
		pgnMovesArea.setCaretPosition(pgnMovesArea.getDocument().getLength());
	}

	/**
	 * Erstellt das Panel mit PGN-Anzeige und Undo-/Redo-Buttons.
	 *
	 * @return JPanel mit Steuerungsleiste für Züge und Spielstand
	 */
	private JPanel northPanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

		JPanel pgnPanel = new JPanel(new BorderLayout());
		setPGNScore();
		pgnPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
		pgnPanel.add(pgnHeaderArea, BorderLayout.NORTH); // Keep PGN header static for now

		// ✅ Use helper method to wrap pgnMovesArea cleanly
		JPanel sanWrapperPanel = wrapWithTitledScrollPane(pgnMovesArea, "SAN-History");
		pgnPanel.add(sanWrapperPanel, BorderLayout.CENTER);

		// Undo/Redo Button Panel
		JPanel actionPanel = new JPanel();
		JButton undoButton = new JButton("Undo");
		JButton redoButton = new JButton("Redo");

		undoButton.addActionListener(e -> chessGameController.undo());
		redoButton.addActionListener(e -> chessGameController.redo());

		actionPanel.add(undoButton);
		actionPanel.add(redoButton);

		// Final assembly
		panel.add(pgnPanel);
		panel.add(Box.createVerticalStrut(5));
		panel.add(actionPanel);

		return panel;
	}

	/**
	 * Erstellt die horizontalen Koordinatenlabels (a–h).
	 *
	 * @return Panel mit Buchstaben
	 */
	private JPanel createLetterLabels() {
		JPanel panel = new JPanel(new GridLayout(1, 8));
		panel.setPreferredSize(new Dimension(0, 20));

		for (char c = 'a'; c <= 'h'; c++) {
			JLabel label = new JLabel(String.valueOf(c), SwingConstants.CENTER);
			panel.add(label);
		}

		return panel;
	}

	/**
	 * Erstellt die vertikalen Koordinatenlabels (1-8).
	 *
	 * @return Panel mit Zahlen
	 */
	private JPanel createNumberLabels() {
		JPanel panel = new JPanel(new GridLayout(8, 1));
		panel.setPreferredSize(new Dimension(20, 0));

		for (int i = 8; i >= 1; i--) {
			JLabel label = new JLabel(String.valueOf(i), SwingConstants.CENTER);
			panel.add(label);
		}

		return panel;
	}

	/**
	 * Normalisiert Dateinamen und fragt ggf. vor dem Überschreiben.
	 *
	 * @param file Die vom Benutzer gewählte Datei
	 * @return Datei mit .pgn-Endung oder null, wenn abgebrochen
	 */
	private File normalizeSaveFile(File file) {
		String name = file.getName();
		if (!name.toLowerCase().endsWith(".pgn"))
			file = new File(file.getParentFile(), name + ".pgn");
		if (file.exists()) {
			int ans = JOptionPane.showConfirmDialog(this,
					"Datei „" + file.getName() + "“ existiert bereits. Überschreiben?", "Bestätigung",
					JOptionPane.YES_NO_OPTION);
			if (ans != JOptionPane.YES_OPTION)
				return null;
		}
		return file;
	}

	/**
	 * Hilfsmethode zum Erstellen eines Panels mit Titelrahmen und unsichtbarem
	 * Scrollbar.
	 *
	 * @param area  JTextArea, die gescrollt werden soll
	 * @param title Titel für den Rahmen (z. B. „SAN-History“)
	 * @return JPanel mit Titelrahmen und eingerahmter ScrollPane
	 */
	private JPanel wrapWithTitledScrollPane(JTextArea area, String title) {
		area.setFont(new Font("Monospaced", Font.PLAIN, 12));
		area.setBackground(new Color(245, 245, 245));
		area.setBorder(null);
		area.setLineWrap(false);

		JScrollPane scrollPane = new JScrollPane(area, JScrollPane.VERTICAL_SCROLLBAR_NEVER,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
		scrollPane.setBackground(new Color(245, 245, 245));

		JScrollBar hbar = scrollPane.getHorizontalScrollBar();
		hbar.setPreferredSize(new Dimension(0, 0));
		hbar.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
			@Override
			protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
			}

			@Override
			protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
			}
		});

		scrollPane.addMouseWheelListener(e -> {
			int amount = e.getWheelRotation() * hbar.getUnitIncrement();
			hbar.setValue(hbar.getValue() + amount);
		});

		JPanel wrapper = new JPanel(new BorderLayout());
		wrapper.setBorder(BorderFactory.createTitledBorder(title));
		wrapper.add(scrollPane, BorderLayout.CENTER);
		return wrapper;
	}

}
