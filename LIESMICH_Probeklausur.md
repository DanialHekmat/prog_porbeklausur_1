# Probeklausur Programmierung 1 — so geht es

Die Probeklausur läuft wie die echte Klausur: ein Maven-Projekt, vorgegebene Klassen, Bewertung
durch Tests. **Jeder bestandene Test gibt einen Punkt, 60 Punkte insgesamt, 30 zum Bestehen.**

## 1. Projekt öffnen

- **IntelliJ:** *File → Open* und den entpackten Ordner wählen (die Datei `pom.xml` liegt darin).
- **Eclipse:** *File → Import → Maven → Existing Maven Projects* und den entpackten Ordner wählen.

Beim ersten Öffnen lädt Maven Bibliotheken herunter, das dauert einen Moment und braucht Internet.

## 2. Aufgaben

Der Aufgabentext liegt als PDF unter `docs/`. Die Klassen stehen in
`src/main/java/de/dhbw/assignments/exam/impl/`. Die Beschreibung steht auch als Kommentar über jeder
Methode. **Das Interface `Versandfaehig` ist vorgegeben und darf nicht verändert werden.**

Die Struktur der vorgegebenen Methoden (Name, Parameter, Modifier) darf nicht verändert werden.
Eigene Hilfsmethoden dürft ihr ergänzen. Die `main`-Methoden sind zum Ausprobieren da und werden nicht bewertet.

## 3. Selbst prüfen

Die Testklasse `src/test/java/de/dhbw/assignments/exam/impl/ExamUnitTest.java` ausführen:

- **IntelliJ:** grünes Dreieck neben der Klasse
- **Eclipse:** Rechtsklick auf die Klasse → *Run As → JUnit Test*
- **Kommandozeile:** `mvn test`

Zu Beginn sind **alle 60 Tests rot** — das ist richtig. Lest bei einem roten Test die Meldung: Sie sagt,
was erwartet wurde.

## 4. Abgeben

Zip-Datei mit dem Ordner `src/main` und der `pom.xml` — die Testklasse ist nicht nötig.

- **Mit Maven** (empfohlen): `mvn clean package -Dmaven.test.skip -Pmake-submission`. Die Datei
  `programming_1-submission-…zip` entsteht im Ordner `target/`.
  IntelliJ: Run-Konfiguration *Klausur-Abgabe*, Eclipse: `src/eclipse/Klausur-Abgabe.launch`.
- **Von Hand:** `src` und `pom.xml` in eine Zip-Datei packen. Die Endung muss `zip` lauten.

**Plant für die Abgabe 10 Minuten ein.** Der Code muss mindestens kompilieren.
