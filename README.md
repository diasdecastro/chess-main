# Projektdokumentation  
**Titel:** Java Schachspiel  
**Autoren:** Cristian Dias de Castro, Ali Olumee  
**Datum:** [Startdatum]  
**Projektart:** Gruppenprojekt  

---
## 📚 Inhaltsverzeichnis

1. [[#1- Kurzinfo / Abstract]]
2. [[#2-Aufgabenbeschreibung]]
   2.1 [[#🎯 Ziel]]
   2.2 [[#💡 Projektidee]]
   2.3 [[#🧾 Anforderungsdefinition]]
   2.4[[#🧑‍💻 User Stories]]
3. [[#3- Konzeption und Projektplanung]]
   3.1 [[#🏗️ Grobbeschreibung]]
   3.2 [[#📦 Aufteilung / Modularisierung / Packages]] 
   3.3 [[#✅ Prioritätenliste]]  
   3.4 [[#⏱️ Zeitplan & Meilensteine]]
4. [[#4- Testplan]]
5. [[#5- UML-Diagramm]]
6. [[#6-Stand des Projektes]]  
   6.1 [[#✅ Was ist fertig?]]  
   6.2 [[#❌ Was wurde weggelassen?]]
   6.3 [[#⚠️ Macken / bekannte Bugs]] 
   6.4 [[#📊 Workload]]
   6.5 [[#🧑‍🤝‍🧑 Aufteilung der Arbeit in der Gruppe]]
7. [[#7-Funktionsbeschreibung des Programms]]
   7.1 [[#🧭 Bedienungsanleitung]]
8. [[#8-Screenshots]]
9. [[#9- Hinweise zur Übersetzung / JavaDoc]]
10. [[#10- Kommentierung der Tests]]
11. [[#11- Verschiedenes]]
## 1- Kurzinfo / Abstract


Dieses Projekt realisiert ein vollständig funktionales Schachspiel in Java, basierend auf einer modularen, objektorientierten Architektur nach dem Model-View-Controller-(MVC)-Prinzip. Ziel war es, eine intuitive grafische Benutzeroberfläche (Swing), eine robuste Spiellogik mit vollständiger Regelumsetzung (inkl. Sonderregeln wie Rochade, En Passant und Umwandlung) sowie umfassende Testabdeckung durch JUnit bereitzustellen.

Die Anwendung wurde als Zweierteam entwickelt. Dabei lag der Fokus nicht nur auf Funktionalität, sondern auch auf sauberer Architektur, Testbarkeit und Erweiterbarkeit. Als Nebenziel wurde die Integration von PGN-Notation zur Protokollierung von Zügen umgesetzt.

Die Java-Klassen sind durchgehend dokumentiert (JavaDoc), Tests wurden für jede Figur sowie zentrale Steuerungs- und I/O-Komponenten geschrieben.

---


## 2-Aufgabenbeschreibung
### 🎯 Ziel

Ziel des Projekts ist die Entwicklung eines lokal spielbaren Schachprogramms für zwei Spieler auf einem PC. Die Anwendung soll die vollständige Spiellogik gemäß den FIDE-Schachregeln umsetzen, über eine intuitive grafische Oberfläche bedienbar sein und eine klare technische Struktur nach dem MVC-Prinzip aufweisen. Erweiterbarkeit, Testbarkeit und Codequalität (SOLID-Prinzipien) stehen im Vordergrund.

---

### 💡 Projektidee

Die Idee entstand aus dem Wunsch, ein bekanntes, strategisch anspruchsvolles Spiel wie Schach technisch sauber und vollständig umzusetzen – einschließlich aller Sonderregeln und eines GUI-gestützten Spielverlaufs. Gleichzeitig sollte das Projekt dazu dienen, die eigene Softwarearchitektur-Kompetenz zu verbessern und solide OOP-Konzepte in der Praxis zu trainieren.

Features wie Zugrücknahme, Statusanzeige (Schach, Matt), PGN-Kompatibilität und umfassende Tests wurden von Anfang an mitgeplant. Das Projekt ist bewusst so aufgebaut, dass Erweiterungen wie KI-Gegner oder Online-Multiplayer technisch möglich wären.

---

### 🧾 Anforderungsdefinition

#### Funktionale Anforderungen
- Darstellung eines Schachbretts mit 8×8 Feldern
- Regelkonforme Initialposition der Figuren
- Wechselweises Ziehen der Figuren durch zwei Spieler
- Validierung aller Züge (inkl. Schach, Schachmatt, Patt)
- Umsetzung aller Sonderregeln:
  - Rochade
  - En Passant
  - Bauernumwandlung
- Rückgängig-Funktion für letzte(n) Zug/Züge
- Statusanzeige: „Schach“, „Matt“, „Patt“, „Zug von Weiß/Schwarz“
- Logging von Spielzügen (intern & via PGN)
- GUI-Unterstützung mit Java Swing
- Tests für Modell- und Steuerungsklassen

#### Nichtfunktionale Anforderungen
- Objektorientiertes Design nach MVC
- Java 17+, plattformunabhängig
- Gute Testabdeckung mit JUnit
- Lesbarer, wartbarer und erweiterbarer Code
- Dokumentation mit JavaDoc und Markdown

---

### 🧑‍💻 User Stories

| Prio | User Story                                                                                                                 | Zeitaufwand (SOLL) | Zeitaufwand (IST) |
| ---- | -------------------------------------------------------------------------------------------------------------------------- | ------------------ | ----------------- |
| 1    | Als Spieler möchte ich das Spiel starten können, sodass das Schachbrett korrekt initialisiert wird. *(ChessApp, ChessGUI)* | 3h                 | ?                 |
| 2    | Als Spieler möchte ich Figuren gemäß den Schachregeln bewegen können. *(InputController, ChessGame)*                       | 6h                 | ?                 |
| 3    | Als Spieler möchte ich sehen, welche Züge gültig sind. *(ChessGame, Piece, Highlighting)*                                  | 2h                 | ?                 |
| 4    | Als Spieler möchte ich Züge rückgängig machen können. *(ChessGameController)*                                              | 2h                 | ?                 |
| 5    | Als Spieler möchte ich erkennen, ob ich im Schach oder Matt bin. *(ChessGame)*                                             | 3h                 | ?                 |
| 6    | Als Spieler möchte ich Rochade, En Passant und Umwandlung durchführen können. *(ChessGame, Piece-Unterklassen)*            | 5h                 | ?                 |
| 7    | Als Entwickler möchte ich jeden Figurtyp individuell testen. *(BishopTest, RookTest, etc.)*                                | 3h                 | ?                 |
| 8    | Als Entwickler möchte ich die Steuerung des Spiels testen. *(MoveControllerTest, ChessGameControllerTest)*                 | 3h                 | ?                 |
| 9    | Als Spieler möchte ich den Spielverlauf speichern bzw. protokollieren. *(PGNNotation, ChessGameIO)*                        | 2h                 | ?                 |
| 10   | Als Spieler möchte ich das Spiel über eine intuitive GUI bedienen. *(BoardPanel, GhostGlassPane)*                          | 3h                 | ?                 |
|      | **Summe**                                                                                                                  | **32h+**           | ?                 |
## 3- Konzeption und Projektplanung
### 🏗️ Grobbeschreibung

Die Anwendung basiert auf einer klassischen **Model-View-Controller (MVC)**-Architektur:

- **Model**: Kapselt die gesamte Spiellogik (Zugvalidierung, Spielerwechsel, Schachprüfung, Sonderregeln). Hauptklassen: `ChessGame`, `Piece` und ihre Unterklassen.
- **View**: Besteht aus Swing-Komponenten (`BoardPanel`, `SquarePanel`, `GhostGlassPane`, `ChessGUI`), die das Spielfeld visualisieren und Benutzereingaben anzeigen.
- **Controller**: Vermittelt zwischen View und Model. Zentrale Steuerungsklassen: `InputController`, `ChessGameController`, `MoveController`.

Zusätzlich existieren **Utility-Komponenten** für:
- PGN-Erzeugung und -Verarbeitung: `PGNNotation`
- Ein-/Ausgabe: `ChessGameIO`
- Test-Support über `JUnit 5`

Die Architektur ist darauf ausgelegt, modular und testbar zu sein, mit klaren Verantwortlichkeiten je Komponente.

---

### 📦 Modularisierung & Packages

| Package / Bereich | Inhalt / Klassen                                                                  |
| ----------------- | --------------------------------------------------------------------------------- |
| **model**         | `ChessGame`, `Piece`, `King`, `Bishop`, …                                         |
| **controller**    | `InputController`, `ChessGameController`, `MoveController`                        |
| **view (GUI)**    | `ChessApp`, `ChessGUI`, `BoardPanel`, `SquarePanel`, `GhostGlassPane`             |
| **utils / io**    | `PGNNotation`, `ChessGameIO`                                                      |
| **test**          | `ChessGameTest`, `BishopTest`, `ChessGameControllerTest`, `PGNNotationTest`, etc. |

---

### ✅ Prioritätenliste

**Must-Have (Pflichtfunktionalität)**
- Vollständige Spiellogik inkl. Regelprüfung
- Zwei-Spieler-Modus mit GUI
- Zuganzeige & Rückgängig-Funktion
- Spezialregeln (Rochade, En Passant, Umwandlung)
- Testabdeckung mit JUnit
- PGN-Zugprotokollierung

**Nice-to-Have (Zusatzfunktionen)**
- Spiel speichern/laden (teilweise vorhanden)
- Figurwahl bei Umwandlung
- Anpassbare GUI (Themes, Sound, etc.)
- Zug-Animationen
- Undo/Redo-Verlauf mit Mehrschritt-Historie


---

### ⏱️ Zeitplan & Meilensteine

| Meilenstein | Beschreibung | Status | Zieltermin |
|-------------|--------------|--------|------------|
| M1 | MVC-Struktur & Grundklassen (`ChessGame`, `Piece`) | ✅ abgeschlossen | [Datum] |
| M2 | GUI & Board-Visualisierung (`BoardPanel`, `SquarePanel`) | ✅ abgeschlossen | [Datum] |
| M3 | Zentrale Spiellogik + Zugregeln (inkl. Spezialzüge) | ✅ abgeschlossen | [Datum] |
| M4 | Rückgängig-Funktion & Spielstatusprüfung | ✅ abgeschlossen | [Datum] |
| M5 | PGN-Export + I/O-Struktur | ✅ abgeschlossen | [Datum] |
| M6 | Tests für Model, Controller, Utilities | ✅ abgeschlossen | [Datum] |
| M7 | Dokumentation, JavaDoc, Screenshots, PDF-Export | ⏳ in Arbeit | [Datum] |

> Zieltermine bitte ggf. noch konkretisieren. Alle Meilensteine wurden nach dem Prinzip "test-first where possible" durchgeführt.

## 4- Testplan
### 🔍 Teststrategie

Die Teststrategie zielt auf hohe Testabdeckung in allen logikrelevanten Komponenten ab. Die Tests sind als **JUnit-5 Unit-Tests** implementiert und decken insbesondere ab:

- Zuglogik für alle Figurtypen
- Spielregeln und Zustandsprüfung (`Schach`, `Matt`, `Patt`)
- Kontrolle der Spiellogik (z. B. aktiver Spieler, History)
- Benutzerinteraktionen in Controllerklassen
- Utility-Funktionalität wie PGN-Erzeugung und Dateizugriff

> GUI-Komponenten (Swing) wurden primär **manuell getestet**.

---

### ✅ Vorhandene Tests (nach Komponenten)

#### 📁 Model: Spiellogik

| Testklasse | Testinhalt |
|------------|------------|
| `ChessGameTest.java` | Spielzustände, gültige Züge, Spielerwechsel, Schach/Matt |
| `MoveTest.java` | Repräsentation & Vergleich von Zügen |
| `BishopTest.java`, `RookTest.java`, `QueenTest.java`, `PawnTest.java`, `KingTest.java`, `KnightTest.java` | Bewegungslogik je Figur |
| `PieceTest.java` | Basistests zur Vererbung und Farbe/Typ |

#### 📁 Controller: Steuerung

| Testklasse | Testinhalt |
|------------|------------|
| `ChessGameControllerTest.java` | Steuerung des Spiels (Rückgängig, Neustart, Statusanzeige) |
| `MoveControllerTest.java` | Steuerung von Zügen über Benutzerinteraktion |
| `InputControllerTest.java` | Koordination von Mausklicks zu Logik (falls vorhanden) |

#### 📁 Utility / I/O

| Testklasse | Testinhalt |
|------------|------------|
| `PGNNotationTest.java` | Korrekte Ausgabe von Zügen im PGN-Format |
| `ChessGameIOTest.java` | Lesen & Schreiben von Spielständen (internes Format / PGN) |

---

### 📈 Testabdeckung nach Komponenten

| Komponente | Abdeckung | Testklassen |
|------------|-----------|-------------|
| Spiellogik (Model) | Hoch | `ChessGameTest`, `*Test` für jede Figur |
| Controller | Mittel-Hoch | `ChessGameControllerTest`, `MoveControllerTest` |
| Utilities | Hoch | `PGNNotationTest`, `ChessGameIOTest` |
| GUI | Gering (manuell) | – |

> GUI-Komponenten (`BoardPanel`, `SquarePanel`, `GhostGlassPane`) wurden manuell auf Interaktion, Layout und Darstellung geprüft.

---

### 🧪 Testausführung & Tools

- Alle Tests laufen mit **JUnit 5**
- Organisation in dedizierten Testpaketen
- Testbar über IDE oder CLI (`mvn test`, `gradle test`, falls konfiguriert)
- Kein Mocking-Framework verwendet (nicht erforderlich aufgrund einfacher Abhängigkeiten)

---

### 📌 Ausbaufähige Tests

- Integrationstests zwischen Controller und Model
- Sonderfälle: Unmögliche Rochade, Patt in Endspielen
- Automatisierte GUI-Tests (z. B. mit AssertJ-Swing, TestFX – optional)
- Performance-Test bei sehr langen Partien (PGN mit >200 Zügen)


## 5- UML-Diagramm
TODO: this should be controlled throughly.
### 📖 Beschreibung der Klassenbeziehungen

Das System folgt der MVC-Struktur und ist in folgende Hauptkomponenten gegliedert:

#### 🔹 Model
- `ChessGame`: zentrale Klasse zur Spiellogik und Verwaltung des Spielzustands
- `Piece` (abstrakt): Oberklasse für alle Figuren
  - `King`, `Queen`, `Rook`, `Bishop`, `Knight`, `Pawn` erben davon
- Jede Figur implementiert ihre spezifische `isValidMove`-Logik
- `Move`: Repräsentation eines Spielzugs

#### 🔹 View
- `ChessGUI`: Haupt-GUI mit Initialisierung und Layout
- `BoardPanel`: Container für das Spielfeld
- `SquarePanel`: Darstellung einzelner Felder
- `GhostGlassPane`: Highlighting der Felder und Vorschaueffekte

#### 🔹 Controller
- `InputController`: verarbeitet GUI-Eingaben (z. B. Mausklicks)
- `ChessGameController`: verwaltet Spiellogik, Buttons, Rückgängig etc.
- `MoveController`: kontrolliert konkrete Spielzüge

#### 🔹 Utilities
- `PGNNotation`: wandelt Züge in standardisierte Schachnotation um
- `ChessGameIO`: ermöglicht Speichern/Laden von Spielständen

---

### 📊 Klassendiagramm (PlantUML)

```plantuml
@startuml
' ==== MODEL LAYER ====
abstract class Piece {
  - boolean isWhite
  + boolean isWhite()
  + abstract boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board)
}

Piece <|-- King
Piece <|-- Queen
Piece <|-- Rook
Piece <|-- Bishop
Piece <|-- Knight
Piece <|-- Pawn

class Move {
  - int fromX, fromY
  - int toX, toY
  + int getFromX()
  + int getFromY()
  + int getToX()
  + int getToY()
  + boolean equals(Object o)
}

class ChessGame {
  - Piece[][] board
  - List<Move> moveHistory
  - boolean whiteToMove
  + boolean isCheck()
  + boolean isCheckMate()
  + boolean isStalemate()
  + boolean isValidMove(Move move)
  + void executeMove(Move move)
  + void undoMove()
  + Piece getPieceAt(int x, int y)
}

ChessGame *-- Piece : board
ChessGame --> Move : uses

' ==== CONTROLLER LAYER ====
class ChessGameController {
  - ChessGame game
  - ChessGUI gui
  + void onUndoClicked()
  + void onRestartClicked()
  + void updateGameStatus()
}

class InputController {
  - ChessGame game
  + void handleClick(int x, int y)
}

class MoveController {
  - ChessGame game
  + void handleMove(Move move)
}

ChessGameController --> ChessGame
ChessGameController --> ChessGUI
InputController --> ChessGame
MoveController --> ChessGame

' ==== VIEW (GUI) LAYER ====
class ChessApp {
  + static void main(String[] args)
}

class ChessGUI {
  - BoardPanel boardPanel
  - GhostGlassPane overlay
  + void initialize()
  + void updateBoard()
  + void showMessage(String msg)
}

class BoardPanel {
  - SquarePanel[][] squares
  + void refresh()
  + void highlightMoves(List<Move> moves)
}

class SquarePanel {
  - int x, y
  - Piece piece
  + void render()
  + void setPiece(Piece p)
}

class GhostGlassPane {
  + void drawHover(int x, int y)
  + void clear()
}

ChessApp --> ChessGUI
ChessGUI *-- BoardPanel
ChessGUI *-- GhostGlassPane
BoardPanel *-- SquarePanel

' ==== UTILITY LAYER ====
class PGNNotation {
  + static String toPGN(List<Move> moves)
}

class ChessGameIO {
  + static void saveGame(ChessGame game, String filePath)
  + static ChessGame loadGame(String filePath)
}

PGNNotation --> Move
ChessGameIO --> ChessGame

@enduml
```

---

## 6-Stand des Projektes
### ✅ Was ist fertig?

- **MVC-Architektur** vollständig implementiert
  - `ChessGame` als Spiellogik
  - `ChessGUI` / `BoardPanel` als View-Komponenten
  - `ChessGameController`, `InputController`, `MoveController` als Steuerungseinheiten
- **Spiellogik** vollständig:
  - Alle Figurtypen mit ihren jeweiligen Bewegungsmustern implementiert
  - Spezialregeln: Rochade, En Passant, Umwandlung
  - Zugvalidierung inklusive Prüfung auf Schach, Schachmatt, Patt
- **Benutzeroberfläche (GUI)**:
  - Interaktive Darstellung des Spielfelds mit Mouse-Events
  - Visuelle Hervorhebung gültiger Züge (`GhostGlassPane`)
  - Statusanzeige, Buttons (Rückgängig, Neustart)
- **PGN-Integration**:
  - Automatische Notation aller Spielzüge in PGN-Format (`PGNNotation`)
  - Speichern und Laden von Partien (`ChessGameIO`)
- **Testabdeckung (JUnit 5)**:
  - Tests für jede Figur (`BishopTest`, `RookTest`, etc.)
  - Tests für Spiellogik (`ChessGameTest`, `MoveTest`)
  - Controller-Tests (`MoveControllerTest`, `ChessGameControllerTest`)
  - Utility-Tests (`PGNNotationTest`, `ChessGameIOTest`)
- **JavaDoc-Kommentare** in allen relevanten Klassen
- **UML-Diagramm** (PlantUML) erstellt und eingebunden
- **Obsidian-Dokumentation** im Aufbau

---

### ❌ Was wurde (noch) weggelassen?

| Funktion | Begründung |
|----------|------------|
| Spiel gegen KI | Nicht Teil der Projektziele, würde zusätzliche Algorithmen erfordern |
| Netzwerkspiel (Online) | Außerhalb des Umfangs für ein PTP-Projekt |
| Speicherung ins echte Dateiformat (z. B. JSON/XML) | PGN-Format ausreichend für Anwendungsfall |
| Animationen / Sound | Fokus lag auf Funktionalität und Architektur |
| Mehrsprachigkeit | Projekt auf Deutsch ausgelegt; Internationalisierung nicht erforderlich |

---

### ⚠️ Macken / bekannte Bugs

| Bereich | Beschreibung |
|--------|--------------|
| GUI-Interaktion | Beim sehr schnellen Klicken auf Figuren kann es zu inkonsistentem Highlighting kommen |
| Rückgängig-Funktion | Funktioniert nur für einfache Züge; Spezialzüge benötigen noch robustere Behandlung |
| Patt-Erkennung | Funktioniert, aber edge cases nicht vollständig getestet |
| Performance | GUI kann bei sehr langen Partien leicht verzögern (viele Züge/Highlights) |

---

### 📊 Workload

| Abschnitt | Geschätzt (h) | Tatsächlich (h) | Kommentar |
|-----------|---------------|------------------|-----------|
| Architektur & Setup | 4h | [eintragen] | Grundstruktur, MVC |
| Spiellogik & Figuren | 10h | [eintragen] | inkl. Spezialzüge |
| GUI-Entwicklung | 8h | [eintragen] | Board, Panels, Events |
| Controller-Logik | 5h | [eintragen] | Steuerung, Button-Funktionen |
| Testimplementierung | 6h | [eintragen] | Figur- und Kontrolltests |
| Dokumentation & UML | 3h | [eintragen] | Markdown, JavaDoc, PDF |
| **Gesamt** | **36h** | **[gesamt eintragen]** | ohne Polishing und Debugging |

---

### 🧑‍🤝‍🧑 Aufteilung der Arbeit

| Bereich | Ali Olumee | Cristian Dias de Castro |
|--------|------------|--------------------------|
| GUI-Design (Board, Panels) | 🟡 teilw. | 🟢 Schwerpunkt |
| PGN-Verwaltung, History | 🟢 Schwerpunkt | 🟡 teilw. |
| Spiellogik (`ChessGame`, `Piece`) | 🟢 gemeinsam | 🟢 gemeinsam |
| Controller-Logik | 🟢 gemeinsam | 🟢 gemeinsam |
| Tests | 🟡 Fokus auf Controller-Tests | 🟡 Fokus auf Modell-Tests |
| Dokumentation | 🟢 gemeinsam | 🟢 gemeinsam |

> Zusammenarbeit erfolgte weitgehend im **Pair Programming** mit abwechselnden Rollen. Aufgaben wurden regelmäßig koordiniert und gemeinsam gelöst.

----

## 7-Funktionsbeschreibung des Programms

Das Schachspiel ist eine vollständige Java-Anwendung mit grafischer Benutzeroberfläche (GUI) für zwei Spieler. Es basiert auf einer MVC-Architektur und beinhaltet die vollständige Schachlogik inklusive Sonderregeln, Rückgängig-Funktion und PGN-Protokollierung.

### 🔧 Kernfunktionen

| Funktion               | Beschreibung                                                                 |
|------------------------|------------------------------------------------------------------------------|
| GUI-Spielfeld          | Visualisierung des Spielbretts als 8×8 Felder mit Figuren                    |
| Figurenbewegung        | Steuerung durch Mausklicks (Quelle → Ziel), keine Drag-and-Drop-Logik        |
| Gültige Züge anzeigen  | Hervorhebung der erlaubten Ziel-Felder durch Overlay (`GhostGlassPane`)     |
| Spezialregeln          | Unterstützung für En Passant, Rochade, Bauernumwandlung (standardmäßig Dame)|
| Rückgängig             | Rücknahme des letzten Zuges über Button oder Steuerung                       |
| Spielstatusanzeige     | Anzeige von „Schach“, „Matt“, „Patt“ und aktuellem Spieler                   |
| PGN-Protokollierung    | Automatische Erzeugung von PGN-Notation für Spielverlauf                    |
| Spielstart/-neustart   | Initialisierung über `ChessApp` oder GUI-Schaltflächen                      |
| Tests                  | Unit-Tests für Model, Controller und Utility-Klassen mit JUnit 5             |

## 🧭 Bedienungsanleitung

### ▶️ Starten des Programms

1. Kompiliere den Code über die Konsole: `javac -d out src/*.java`  
2. Starte das Programm mit: `java -cp out ChessApp`  
3. `ChessApp.java` ausführen (Main-Klasse)
4. Das GUI-Fenster öffnet sich automatisch mit dem Spielfeld
5. Alternativ: In einer IDE wie IntelliJ oder Eclipse `ChessApp.java` als Main-Klasse ausführen.

---

### 🕹️ Spielverlauf

- Weiß beginnt mit dem ersten Zug.
- Klicke auf eine eigene Figur → gültige Züge werden hervorgehoben.
- Klicke auf ein Ziel-Feld → die Figur wird gezogen.
- Danach ist der gegnerische Spieler an der Reihe.
- Spezialzüge (`Rochade`, `En Passant`, `Umwandlung`) werden automatisch erkannt und korrekt ausgeführt.
- Der Spielstatus (`Schach`, `Matt`, `Patt`) wird live angezeigt.
- Ein Button erlaubt das Rückgängigmachen des letzten Zugs.
- Das Spiel endet bei `Schachmatt`, `Patt` oder Neustart.

---

### 📌 Hinweise zur Nutzung

- Alle Züge erfolgen durch zwei Mausklicks und Drag & Drop.
- `Rochade` und `Umwandlung` funktionieren automatisch bei gültiger Stellung.
- `Umwandlung` erfolgt über Auswahlmenü.
- Das Programm erzeugt intern eine `PGN`-Notation des Spiels.
- Der Spielstand kann über die Utility-Klassen geladen/gespeichert werden.
- Das Programm wird über das Fenster geschlossen oder per `Neustart`-Button neu gestartet.

---

### 💡 Entwicklertipps

- Einstiegspunkt: `ChessApp.java` → erzeugt `ChessGUI`
- View-Komponenten: `ChessGUI`, `BoardPanel`, `SquarePanel`, `GhostGlassPane`
- Steuerung: `InputController`, `ChessGameController`, `MoveController`
- Spiellogik: `ChessGame`, `Move`, `Piece` und deren Unterklassen
- PGN-Verwaltung: `PGNNotation`, Dateioperationen über `ChessGameIO`

---

## 8-Screenshots
## 🖼️ Screenshots

### Startbildschirm

Hier wird das leere Schachbrett beim Start des Programms angezeigt, mit allen Figuren in ihrer Standard-Startposition.

![Startbildschirm](images/screenshot_start.png)

---

### Zugauswahl & Hervorhebung

Beispiel: Der Benutzer hat einen weißen Läufer ausgewählt. Alle gültigen Zielfelder werden durch farbige Markierung hervorgehoben (`GhostGlassPane`).

![Zugauswahl](images/screenshot_highlight.png)

---

### Schach / Schachmatt (THIS MIGHT NOT BE NEEDED)

Anzeige eines Schach-Zustands in der GUI mit Textmeldung. Die betroffene Figur ist ebenfalls farblich markiert.

![Schachmeldung](images/screenshot_check.png)

---

### Rückgängig-Funktion

Demonstration der Rückgängig-Funktion über den Button. Der zuletzt getätigte Zug wird rückgängig gemacht und das Brett aktualisiert.

![Rückgängig-Funktion](images/screenshot_undo.png)

---

### Endzustand (Matt)

Ein Beispiel für das Spielende bei Schachmatt. Die GUI zeigt einen Hinweis, und weitere Züge sind blockiert.

![Spielende - Schachmatt](images/screenshot_mate.png)

---

> 📁 Hinweis: Bitte stelle sicher, dass alle Bilder unter `images/` im Obsidian-Vault abgelegt sind. Alternativ kannst du sie direkt in die Obsidian-Seite ziehen und Obsidian erzeugt automatisch korrekte Links.

---

## 9- Hinweise zur Übersetzung / JavaDoc

Dieses Projekt wurde vollständig in `Java 17` entwickelt und verwendet ausschließlich Standardbibliotheken (insbesondere `javax.swing` für die GUI). Es ist plattformunabhängig und benötigt keine externen Frameworks oder Build-Tools.

---

### 🔧 Kompilierung & Ausführung

#### Kompilierung

Im Hauptverzeichnis des Projekts kann das Projekt mit folgendem Befehl kompiliert werden:

- `javac -d out src/*.java`

Dies kompiliert alle `.java`-Dateien aus dem `src/`-Verzeichnis und legt sie im Ordner `out/` ab.

#### Ausführung

Nach erfolgreicher Kompilierung kann das Spiel mit folgendem Befehl gestartet werden:

- `java -cp out ChessApp`

Alternativ kann das Projekt direkt in einer IDE (z. B. IntelliJ IDEA oder Eclipse) über die `ChessApp.java` gestartet werden.

---

### 📝 JavaDoc-Dokumentation

Alle öffentlichen Klassen, Methoden und Konstruktoren wurden mit JavaDoc-Kommentaren versehen. Ziel der Dokumentation ist:

- Verständlichkeit der Struktur und Funktionen
- Dokumentation von Parametern und Rückgabewerten
- Erklärungen zu abstrakten Methoden und Designentscheidungen

---

### 📄 JavaDoc-Erzeugung

Die JavaDoc-HTML-Dateien können mit folgendem Befehl erzeugt werden:

- `javadoc -d doc -author -version -private -use src/*.java`

Dabei wird die gesamte Dokumentation im Verzeichnis `doc/` gespeichert.

#### Erklärung der Optionen:

| Option              | Beschreibung                                         |
|---------------------|------------------------------------------------------|
| `-d doc`            | Zielverzeichnis für die HTML-Dokumente               |
| `-author`           | Fügt Autoren-Informationen hinzu                     |
| `-version`          | Fügt Versionsnummern hinzu                           |
| `-private`          | Dokumentiert auch private Klassenmitglieder          |
| `-use`              | Fügt automatische Verlinkungen zu verwandten Klassen hinzu |

---

### 💡 Beispiel: JavaDoc-Kommentar (aus `Piece.java`)

```java
/**
 * Abstrakte Oberklasse für alle Schachfiguren.
 * Jede Unterklasse implementiert eigene Bewegungslogik.
 *
 * @author Ali
 * @version 1.0
 */
public abstract class Piece {

    protected boolean isWhite;

    /**
     * Gibt zurück, ob die Figur weiß ist.
     * @return true, wenn die Figur weiß ist, sonst false
     */
    public boolean isWhite() {
        return isWhite;
    }
    /**
     * Prüft, ob ein bestimmter Zug für diese Figur gültig ist.
     *
     * @param fromX Startspalte
     * @param fromY Startreihe
     * @param toX Zielspalte
     * @param toY Zielreihe
     * @param board Aktueller Zustand des Spielfeldes
     * @return true, wenn der Zug gültig ist
     */
    public abstract boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board);
}
```````
### 📚 Dokumentierte Hauptklassen

- `ChessGame`: Zentrale Spiellogik
- `Piece`: Abstrakte Oberklasse der Figuren
- `King`, `Queen`, `Bishop`, `Rook`, `Knight`, `Pawn`: Figurverhalten
- `ChessGameController`: Spielflusssteuerung
- `InputController`, `MoveController`: Eingabelogik
- `PGNNotation`, `ChessGameIO`: Hilfsklassen für I/O
- `*Test.java`: JUnit-Testklassen mit Methodentests

---

### 📦 Technische Rahmenbedingungen

- Benötigte Java-Version: `Java 17`
- Struktur: Einfache, package-freie Dateistruktur
- Plattformunabhängig: läuft unter Windows, Linux und macOS
- GUI basiert vollständig auf `Swing`
- Projekt getestet unter `IntelliJ IDEA`

---

## 10- Kommentierung der Tests

Im Projekt wurden umfangreiche Unit-Tests mit `JUnit 5` geschrieben. Ziel war es, alle Kernkomponenten des Spiels zu überprüfen — insbesondere die Spiellogik (Model), die Steuerlogik (Controller) und wichtige Hilfsklassen (Utilities).

---

### 🔍 Teststrategie

Die Tests sind nach Modulen organisiert:

- **Model-Tests:** Prüfung der Spiellogik, Regelvalidierung und Spezialbewegungen jeder Figur
- **Controller-Tests:** Validierung der Benutzerinteraktionen und deren Auswirkung auf den Spielzustand
- **Utility-Tests:** PGN-Notation, IO-Funktionen

Dabei wurde darauf geachtet, dass jede Methode mindestens einen Testfall besitzt (wenn möglich).

---

### 📁 Übersicht der vorhandenen Testklassen

#### Modell (Spiellogik)

- `ChessGameTest`: Testet Spiellogik, Statusänderungen, Schach, Matt, Patt
- `MoveTest`: Validiert die Repräsentation und Vergleichbarkeit von Zügen
- `BishopTest`, `RookTest`, `KnightTest`, `PawnTest`, `QueenTest`, `KingTest`: Prüfen korrekte Bewegungsregeln jeder Figur

#### Controller

- `ChessGameControllerTest`: Testet Spielfluss, Neustart, Rückgängig, Statusanzeige
- `MoveControllerTest`: Verarbeitet Benutzeraktionen in `MoveController`
- `InputControllerTest`: Verknüpft Mausklicks mit Spiel-Logik

#### Utilities

- `PGNNotationTest`: Validiert korrekte Umwandlung von Zügen in PGN
- `ChessGameIOTest`: Testet Speichern und Laden von Spielzuständen

---

### 🧪 Beispiel: Testfall `BishopTest`

```java
@Test
public void testBishopValidMoveDiagonal() {
    Bishop bishop = new Bishop(true);
    Piece[][] board = new Piece[8][8];
    board[4][4] = bishop;

    boolean result = bishop.isValidMove(4, 4, 6, 6, board);

    assertTrue(result);
}

```````
---
### 🧠 Bewertung der Testabdeckung

**Spiellogik (Model):** Hoch  
Alle Figuren wurden einzeln getestet, inklusive Spezialregeln wie En Passant, Rochade und Umwandlung. Der zentrale Spielstatus (`isCheck`, `isMate`, etc.) ist ebenfalls vollständig abgedeckt.

**Controller:** Mittel bis hoch  
Die zentralen Steuerungsfunktionen wie `Rückgängig`, `Neustart`, sowie das Auslösen von Zügen wurden über die Controller-Tests abgedeckt. Extremfälle (z. B. mehrfaches Undo in Kombination mit Spezialzügen) könnten weiter vertieft werden.

**Utilities:** Hoch  
Die PGN-Erzeugung und das Speichern/Laden des Spiels funktionieren zuverlässig und sind mit Tests abgesichert.

**GUI:** Gering  
Die grafische Oberfläche wurde manuell getestet. Automatisierte Tests sind nicht implementiert, wären aber durch zusätzliche Tools (z. B. TestFX, AssertJ-Swing) ergänzbar.

---

### 💬 Fazit

Die Tests decken alle kritischen Teile der Spiellogik und Steuerung zuverlässig ab. Besonders positiv hervorzuheben ist die konsequente Trennung von Logik und Darstellung, was das Testen vereinfacht hat.  
Die Teststruktur ist übersichtlich, logisch benannt und leicht erweiterbar. Auch unter Zeitdruck wurde auf sinnvolle Testabdeckung geachtet. Für eine Weiterentwicklung wären automatisierte GUI-Tests eine sinnvolle Ergänzung.

## 11- Verschiedenes

## 📎 Verschiedenes

### 💻 Entwicklungsumgebung

- Programmiert wurde mit `IntelliJ IDEA` auf `macOS` und `Windows`.
- Die Versionierung erfolgte lokal, ein Git-Repository ist optional vorgesehen.
- Java-Version: `17`, ohne externe Libraries oder Build-Tools.
- Die Projektstruktur wurde bewusst einfach gehalten: alle `.java`-Dateien liegen in einem flachen `src/`-Verzeichnis.
- Dokumentation wurde in `Obsidian` mit Markdown erstellt und exportiert.

---

### 🧠 Besondere Herausforderungen

- **Backtick-Eingabe auf deutschem Mac-Keyboard:** führte zu anfänglichen Markdown-Fehlern in Obsidian, wurde jedoch erfolgreich gelöst.
- **GUI-Synchronisation:** Das Zusammenspiel von Spiellogik und GUI-Zustand (z. B. Hervorhebung gültiger Züge) erforderte präzise Koordination über `GhostGlassPane` und `Controller`.
- **Sonderregeln im Schach:** Die korrekte Implementierung von En Passant, Rochade und Umwandlung war komplex und erforderte gezielte Tests.
- **Undo-Logik:** Rückgängig-Funktion bei Spezialzügen (z. B. Rochade rückgängig machen) war fehleranfällig und wurde iterativ verbessert.

---

### 🔁 Wiederverwendbare Komponenten

- Die `Piece`-Struktur mit Vererbung ist leicht erweiterbar (z. B. für Crazyhouse/Custom Varianten).
- `PGNNotation` kann unabhängig vom GUI-Teil zur Notation verwendet werden.
- `ChessGameIO` ermöglicht einfache Speicherung/Ladung von Spielzuständen und kann leicht auf Dateiformate erweitert werden (z. B. JSON).

---

### 🧠 Genutzte Java-Klassen & Konzepte

- `javax.swing`: GUI-Komponenten (`JPanel`, `JFrame`, `MouseAdapter`, etc.)
- `ArrayList`, `List`, `Arrays`: Sammlungstypen für Zuglisten und Board-Management
- `assertTrue`, `assertFalse`, `@Test`: JUnit-Tests
- `File`, `BufferedReader`, `PrintWriter`: für I/O

---

### 🧩 Was wurde neu erarbeitet?

- PGN-Formatlogik: selbstständig recherchiert und umgesetzt
- Spielregeln: detaillierte Recherche von Sonderregeln und Grenzfällen
- MVC-Struktur: Planung und Einhaltung im gesamten Projekt
- Umgang mit Swing-Events: Umsetzung der Mausinteraktion in Spielflusslogik

---

### 📂 Strukturüberblick des Projekts

- `ChessApp.java`: Einstiegspunkt
- `ChessGUI.java`: Initialisierung und Layout
- `BoardPanel`, `SquarePanel`: Spielfeld-GUI
- `GhostGlassPane`: Overlays und Highlighting
- `InputController`, `MoveController`, `ChessGameController`: Steuerlogik
- `ChessGame`, `Piece`, `Move`: zentrale Spiellogik
- `PGNNotation`, `ChessGameIO`: Hilfsklassen
- `*Test.java`: modulare Testabdeckung mit `JUnit 5`



-----

## 12 – Reflexion & Lessons Learned

### Was lief gut
- Die modulare Trennung von Logik, GUI und Steuerung funktionierte stabil und erleichterte die Fehlersuche.
- Pair Programming und regelmäßige Abstimmungen beschleunigten die Entwicklung und minimierten Fehler.

### Was war schwierig
- Die Rückgängig-Funktion bei Spezialzügen (z. B. Rochade) erforderte viele Iterationen.
- Die saubere Implementierung von Umwandlung und En Passant war komplexer als gedacht.

### Was würden wir beim nächsten Mal anders machen
- Frühzeitig Interfaces definieren und mehr Test-First-Prinzip anwenden.
- JavaDoc und Exporttests früher im Projekt integrieren.
- GUI-Tests automatisieren (z. B. mit AssertJ-Swing oder TestFX).

**ENDE DER DOKUMENTATION**
