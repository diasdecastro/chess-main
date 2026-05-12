# PTP 2025 Projektdokumentation

**Titel:** Java Schachspiel  
**Autoren:** Cristian Dias de Castro, Ali Olumee  
**Datum:** 05.06.2025  
**Projektart:** Gruppenprojekt  

---

## Inhaltsverzeichnis

- [PTP 2025 Projektdokumentation](#ptp-2025-projektdokumentation)
  - [Inhaltsverzeichnis](#inhaltsverzeichnis)
  - [1- Kurzinfo / Abstract](#1--kurzinfo--abstract)
  - [2-Aufgabenbeschreibung](#2-aufgabenbeschreibung)
    - [2.1 Ziel](#21-ziel)
    - [2.2 Projektidee](#22-projektidee)
    - [2.3 Anforderungsdefinition](#23-anforderungsdefinition)
      - [Funktionale Anforderungen](#funktionale-anforderungen)
      - [Nichtfunktionale Anforderungen](#nichtfunktionale-anforderungen)
    - [2.4 User Stories](#24-user-stories)
  - [3- Konzeption und Projektplanung](#3--konzeption-und-projektplanung)
    - [3.1 Grobbeschreibung](#31-grobbeschreibung)
    - [3.2 Modularisierung \& Packages](#32-modularisierung--packages)
    - [3.3 Prioritätenliste](#33-prioritätenliste)
      - [Must-Have (Pflichtfunktionalität)](#must-have-pflichtfunktionalität)
      - [Nice-to-Have (Zusatzfunktionen)](#nice-to-have-zusatzfunktionen)
  - [4- Testplan](#4--testplan)
    - [4.1 Teststrategie](#41-teststrategie)
    - [4.2 Testabdeckung nach Packages](#42-testabdeckung-nach-packages)
    - [4.3 Testausführung \& Tools](#43-testausführung--tools)
    - [4.4 Ausbaufähige Tests](#44-ausbaufähige-tests)
  - [5-Stand des Projektes](#5-stand-des-projektes)
    - [5.1 Was ist fertig?](#51-was-ist-fertig)
    - [5.2 Was wurde (noch) weggelassen?](#52-was-wurde-noch-weggelassen)
    - [5.3 Aufteilung der Arbeit](#53-aufteilung-der-arbeit)
  - [6- Hinweise zur Übersetzung / JavaDoc](#6--hinweise-zur-übersetzung--javadoc)
    - [6.1 JavaDoc-Dokumentation](#61-javadoc-dokumentation)
    - [6.2 Beispiel: JavaDoc-Kommentar (aus `Piece.java`)](#62-beispiel-javadoc-kommentar-aus-piecejava)
  - [7- Verschiedenes](#7--verschiedenes)
    - [7.1 Spielverlauf](#71-spielverlauf)
    - [7.2 Besondere Herausforderungen](#72-besondere-herausforderungen)
  - [8 – Rückblick und Erkenntnisse](#8--rückblick-und-erkenntnisse)
    - [Was lief gut](#was-lief-gut)
    - [Was war schwierig](#was-war-schwierig)
    - [Was würden wir beim nächsten Mal anders machen](#was-würden-wir-beim-nächsten-mal-anders-machen)

---

## 1- Kurzinfo / Abstract

Dieses Projekt realisiert ein vollständig funktionales Schachspiel in Java, basierend auf einer modularen, objektorientierten Architektur nach dem Model-View-Controller-(MVC)-Prinzip. Ziel war es, eine intuitive grafische Benutzeroberfläche (Swing), eine robuste Spiellogik mit vollständiger Regelumsetzung (inkl. Sonderregeln wie Rochade und Umwandlung) sowie umfassende Testabdeckung durch JUnit bereitzustellen.

Die Anwendung wurde als Zweierteam entwickelt. Dabei lag der Fokus nicht nur auf Funktionalität, sondern auch auf sauberer Architektur, Testbarkeit und Erweiterbarkeit. Als Nebenziel wurde die Integration von PGN-Notation zur Protokollierung von Zügen umgesetzt.

Die Java-Klassen sind durchgehend dokumentiert (JavaDoc), Tests wurden für jede Figur sowie zentrale Steuerungs- und I/O-Komponenten geschrieben.

---

## 2-Aufgabenbeschreibung

### 2.1 Ziel

Ziel des Projekts ist die Entwicklung eines lokal spielbaren Schachprogramms für zwei Spieler auf einem PC. Die Anwendung soll die Spiellogik gemäß den FIDE-Schachregeln umsetzen, über eine intuitive grafische Oberfläche bedienbar sein und eine klare technische Struktur nach dem MVC-Prinzip aufweisen. Erweiterbarkeit, Testbarkeit und Codequalität stehen im Vordergrund.

### 2.2 Projektidee

Die Idee entstand aus dem Wunsch, ein bekanntes, strategisch anspruchsvolles Spiel wie Schach technisch sauber und vollständig umzusetzen - einschließlich aller Sonderregeln und eines GUI-gestützten Spielverlaufs. Gleichzeitig sollte das Projekt dazu dienen, die eigene Softwarearchitektur-Kompetenz zu verbessern und solide OOP-Konzepte in der Praxis zu trainieren.

Features wie Zugrücknahme, Statusanzeige (Schach, Matt), PGN-Kompatibilität und umfassende Tests wurden von Anfang an mitgeplant.

### 2.3 Anforderungsdefinition

#### Funktionale Anforderungen

- Darstellung eines Schachbretts mit 8x8 Feldern
- Regelkonforme Initialposition der Figuren
- Wechselweises Ziehen der Figuren durch zwei Spieler
- Validierung aller Züge (inkl. Schach, Schachmatt, Patt)
- Umsetzung von Sonderregeln:
  - Rochade
  - Bauernumwandlung
- Rückgängig-Funktion für letzte(n) Zug/Züge
- Statusanzeige: "Schach", "Matt", "Patt", "Zug von Weiß/Schwarz"
- Logging von Spielzügen (intern & via PGN)
- GUI-Unterstützung mit Java Swing
- Tests für Modell- und Steuerungsklassen

#### Nichtfunktionale Anforderungen

- Objektorientiertes Design nach MVC
- Java 17+, plattformunabhängig
- Gute Testabdeckung mit JUnit
- Lesbarer, wartbarer und erweiterbarer Code
- Dokumentation mit JavaDoc und Markdown

### 2.4 User Stories

| Prio | User Story | Zeitaufwand (SOLL) | Zeitaufwand (IST) |
| ---- | ---------- | ------------------ | ----------------- |
| 1 | Spiel starten, Brett anzeigen, GUI (`ChessApp`, `ChessGUI`) | 5h | 7h |
| 2 | Figuren gemäß Regeln bewegen (`InputController`, `ChessGame`) | 10h | 10h |
| 3 | Gültige Züge anzeigen (Highlighting etc.) | 4h | 3h |
| 4 | Züge rückgängig machen (`ChessGameController`) | 4h | 8h |
| 5 | Schach / Matt erkennen | 1h | 1h |
| 6 | Rochade, Umwandlung | 3h | 8h |
| 7 | Figur-Tests (`BishopTest` etc.) | 5h | 4h |
| 8 | Steuerung testen (`MoveControllerTest` etc.) | 4h | 3h |
| 9 | Spielstand speichern/laden (PGN, IO) | 5h | 10h |
| 10 | Intuitive GUI (Drag & Drop, `GhostGlassPane`) | 6h | 8h |
| 11 | Planung, Architektur, Story-Erstellung | 2h | 2h |
| 12 | Debugging, Bugfixes, Refactoring | 5h | 15h |
| 13 | Dokumentation, Javadoc, Abgabevorbereitung | 7h | 7h |
| | **Summe (Team)** | **61h** | **86** |

---

## 3- Konzeption und Projektplanung

### 3.1 Grobbeschreibung

Die Anwendung basiert auf einer klassischen **Model-View-Controller (MVC)**-Architektur:

- **Model:** Kapselt die gesamte Spiellogik (Zugvalidierung, Spielerwechsel, Schachprüfung, Sonderregeln). Hauptklassen: `ChessGame`, `Piece` und ihre Unterklassen.
- **View:** Besteht aus Swing-Komponenten (`BoardPanel`, `SquarePanel`, `GhostGlassPane`, `ChessGUI`), die das Spielfeld visualisieren und Benutzereingaben anzeigen.
- **Controller:** Vermittelt zwischen View und Model. Zentrale Steuerungsklassen: `InputController`, `ChessGameController`, `MoveController`.

Zusätzlich existieren **Utility-Komponenten** für:

- PGN-Erzeugung und -Verarbeitung: `PGNNotation`
- Ein-/Ausgabe: `ChessGameIO`
- Test-Support über `JUnit 5`

Die Architektur ist darauf ausgelegt, modular und testbar zu sein, mit klaren Verantwortlichkeiten je Komponente.

### 3.2 Modularisierung & Packages

| Package / Bereich | Inhalt / Klassen |
| ----------------- | ---------------- |
| `model` | `ChessGame`, `Piece`, `King`, `Bishop`, ... |
| `controller` | `InputController`, `ChessGameController`, `MoveController` |
| `view (GUI)` | `ChessApp`, `ChessGUI`, `BoardPanel`, `SquarePanel`, `GhostGlassPane` |
| `utils / io` | `PGNNotation`, `ChessGameIO` |
| `test` | `ChessGameTest`, `BishopTest`, `ChessGameControllerTest`, `PGNNotationTest`, etc. |

### 3.3 Prioritätenliste

#### Must-Have (Pflichtfunktionalität)

- Vollständige Spiellogik inkl. Regelprüfung
- Zwei-Spieler-Modus mit GUI
- Zuganzeige & Rückgängig-Funktion
- Spezialregeln (Rochade, Umwandlung)
- Testabdeckung mit JUnit
- PGN-Zugprotokollierung

#### Nice-to-Have (Zusatzfunktionen)

- Spiel speichern/laden
- Figurwahl bei Umwandlung
- Anpassbare GUI (Themes, Sound, etc.)
- Zug-Animationen
- Undo/Redo-Verlauf mit Historie

---

## 4- Testplan

### 4.1 Teststrategie

Die Teststrategie zielt auf hohe Testabdeckung in allen logikrelevanten Komponenten ab. Die Tests sind als **JUnit-5 Unit-Tests** implementiert und decken insbesondere ab:

- Zuglogik für alle Figurtypen
- Spielregeln und Zustandsprüfung (`Schach`, `Matt`, `Patt`)
- Kontrolle der Spiellogik (z.B. aktiver Spieler, History)
- Utility-Funktionalität wie PGN-Erzeugung und Dateizugriff

GUI-Komponenten (Swing) wurden primär manuell getestet.

### 4.2 Testabdeckung nach Packages

| Package | Abdeckung |
| ------- | --------- |
| View | 56,9 % |
| Model | 89,8% |
| Controller | 69,2% |
| Utils | 90,9% |

Die eingeschränkte Testabdeckung in den Bereichen View und Controller ist darauf zurückzuführen, dass keine automatisierten Integrationstests entwickelt wurden. Stattdessen erfolgte die Prüfung der Nutzerinteraktionen (z.B. Mausereignisse, GUI-Antworten) ausschließlich manuell.

### 4.3 Testausführung & Tools

- Alle Tests laufen mit `JUnit 5`
- Organisation in dedizierten Testpaketen
- Testbar über IDE oder CLI (falls konfiguriert)

### 4.4 Ausbaufähige Tests

- Integrationstests.
- Sonderfälle: Unmögliche Rochade, Patt in Endspielen
- Automatisierte GUI-Tests
- Performance-Test bei sehr langen Partien (PGN mit >200 Zügen)

---

## 5-Stand des Projektes

### 5.1 Was ist fertig?

- **MVC-Architektur** vollständig implementiert
  - `ChessGame` als Spiellogik
  - `ChessGUI` / `BoardPanel` als View-Komponenten
  - `ChessGameController`, `InputController`, `MoveController` als Steuerungseinheiten
- **Spiellogik** vollständig:
  - Alle Figurtypen mit ihren jeweiligen Bewegungsmustern implementiert
  - Spezialregeln: Rochade, Umwandlung
  - Zugvalidierung inklusive Prüfung auf Schach, Schachmatt, Patt
- **Benutzeroberfläche (GUI):**
  - Interaktive Darstellung des Spielfelds mit Mouse-Events
  - Visuelle Hervorhebung gültiger Züge
  - Statusanzeige, Buttons (Rückgängig)
- **PGN-Integration:**
  - Automatische Notation aller Spielzüge in PGN-Format (`PGNNotation`)
  - Speichern und Laden von Partien (`ChessGameIO`)
- **Testabdeckung (JUnit 5):**
  - Tests für jede Figur (`BishopTest`, `RookTest`, etc.)
  - Tests für Spiellogik (`ChessGameTest`, `MoveTest`)
  - Controller-Tests (`MoveControllerTest`, `ChessGameControllerTest`)
  - Utility-Tests (`PGNNotationTest`, `ChessGameIOTest`)
- **JavaDoc-Kommentare** in allen relevanten Klassen

### 5.2 Was wurde (noch) weggelassen?

| Funktion | Begründung |
| -------- | ---------- |
| Spiel gegen KI | Nicht Teil der Projektziele, würde zusätzliche Algorithmen erfordern |
| Netzwerkspiel (Online) | Außerhalb des Umfangs für ein PTP-Projekt |
| Animationen / Sound | Fokus lag auf Funktionalität und Architektur |
| Mehrsprachigkeit | Projekt auf Deutsch ausgelegt; Internationalisierung nicht erforderlich |

### 5.3 Aufteilung der Arbeit

| Bereich | Ali Olumee | Cristian Dias de Castro |
| ------- | ---------- | ----------------------- |
| GUI-Design (Board, Panels) | 🟡 teilw. | 🟢 Schwerpunkt |
| PGN-Verwaltung, History | 🟢 Schwerpunkt | 🟡 teilw. |
| Spiellogik (`ChessGame`, `Piece`) | 🟢 gemeinsam | 🟢 gemeinsam |
| Controller-Logik | 🟢 gemeinsam | 🟢 gemeinsam |
| Tests | 🟡 Fokus auf Controller-Tests | 🟡 Fokus auf Modell-Tests |
| Dokumentation | 🟢 gemeinsam | 🟢 gemeinsam |

Zusammenarbeit erfolgte weitgehend im **Pair Programming** mit abwechselnden Rollen. Aufgaben wurden regelmäßig koordiniert und gemeinsam gelöst.

---

## 6- Hinweise zur Übersetzung / JavaDoc

Dieses Projekt wurde vollständig in `Java 17` entwickelt und verwendet ausschließlich Standardbibliotheken (insbesondere `javax.swing` für die GUI). Es ist plattformunabhängig und benötigt keine externen Frameworks oder Build-Tools.

### 6.1 JavaDoc-Dokumentation

Alle öffentlichen Klassen, Methoden und Konstruktoren wurden mit JavaDoc-Kommentaren versehen. Ziel der Dokumentation ist:

- Verständlichkeit der Struktur und Funktionen
- Dokumentation von Parametern und Rückgabewerten
- Erklärungen zu abstrakten Methoden und Designentscheidungen

### 6.2 Beispiel: JavaDoc-Kommentar (aus `Piece.java`)

```java
/**
 * Repräsentiert einen Springer im Schachspiel.
 * <p>
 * Der Springer bewegt sich in L-Form (zwei Felder in eine Richtung und eins in die andere)
 * und darf dabei über andere Figuren springen.
 */
public class Knight extends Piece {

    /**
     * Erstellt einen Springer mit der angegebenen Farbe.
     *
     * @param white {@code true}, wenn die Figur weiß ist; sonst schwarz
     */
    public Knight(boolean white) {
    }

    /**
     * Prüft, ob ein gegebener Zug für den Springer gültig ist.
     * <p>
     * Gültig ist eine L-förmige Bewegung (2 Felder in eine Richtung, 1 Feld in die andere),
     * unabhängig von blockierenden Figuren. Das Zielfeld muss leer sein oder eine gegnerische Figur enthalten.
     *
     * @param fromRow Zeile des Startfelds (0-7)
     * @param fromCol Spalte des Startfelds (0-7)
     * @param toRow Zeile des Zielfelds (0-7)
     * @param toCol Spalte des Zielfelds (0-7)
     * @param board Das aktuelle Spielfeld
     * @param game Das aktuelle Spiel (für Kontext, falls nötig)
     * @return {@code true}, wenn der Zug regelkonform ist
     */
    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol,
                               Piece[][] board, ChessGame game) {
    }

    /**
     * Gibt den Bilddateinamen für diese Figur zurück.
     */
    @Override
    public String getImageName() {
    }

    /**
     * Gibt das PGN-Symbol für den Springer zurück ("N").
     */
    @Override
    public String getPGNSymbol() {
    }
}
```

---

## 7- Verschiedenes

### 7.1 Spielverlauf

- Weiß beginnt mit dem ersten Zug.
- Klicke auf eine eigene Figur → gültige Züge werden hervorgehoben.
- Klicke auf ein Ziel-Feld → die Figur wird gezogen.
- Danach ist der gegnerische Spieler an der Reihe.
- Spezialzüge (`Rochade`, `Umwandlung`) werden automatisch erkannt und korrekt ausgeführt.
- Der Spielstatus (`Schach`, `Matt`, `Patt`) wird live angezeigt.
- Ein Button erlaubt das Rückgängigmachen des letzten Zugs.
- Das Spiel endet bei `Schachmatt`, `Patt`.

### 7.2 Besondere Herausforderungen

- **Merge-Konflikte:** Merge-Konflikte im Zusammenhang mit der Versionskontrolle führten stellenweise zu erheblichem Mehraufwand und Stress.
- **Refactoring:** Refactoring um MVC-Architektur zu erreichen war eine Herausforderung.
- **Sonderregeln im Schach:** Die korrekte Implementierung von Rochade und Umwandlung war komplex und erforderte gezielte Tests.
- **Undo-Logik:** Rückgängig-Funktion bei Spezialzügen (z.B. Rochade rückgängig machen) war fehleranfällig und wurde iterativ verbessert.
- **PGN:** Das Erzeugen von Portable Game Notation mit standardisierter Notation (SAN) war erheblich komplexer als anfänglich gedacht.

---

## 8 – Rückblick und Erkenntnisse

### Was lief gut

- Die modulare Trennung von Logik, GUI und Steuerung funktionierte stabil und erleichterte die Fehlersuche.
- Pair Programming und regelmäßige Abstimmungen beschleunigten die Entwicklung und minimierten Fehler.

### Was war schwierig

- Die Rückgängig-Funktion bei Spezialzügen (z.B. Rochade) erforderte viele Iterationen.
- Die saubere Implementierung von Umwandlung und Rochade war komplexer als gedacht.
- Arbeiten mit unbekanntem IDE (Eclipse) war gewöhnungsbedürftig

### Was würden wir beim nächsten Mal anders machen

- Planung der Architektur im Voraus um Refactoring möglichst zu vermeiden.
- Bessere Abstimmung bei Aufgabenverteilung um Merge-Konflikte zu vermeiden.
- Test-First-Prinzip anwenden.

**ENDE DER DOKUMENTATION**