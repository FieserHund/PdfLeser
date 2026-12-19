# PDF Leser – PDFs lesen wie ein E-Book

Native Android-App (Kotlin) für dein Samsung Galaxy XCover7 (läuft auf jedem Android ab Version 10). PDFs werden in echten Fließtext
umgewandelt, sodass Schriftgröße, Schriftart und Farben frei einstellbar sind –
ähnlich wie in der Kobo-App.

## Funktionen

- **Lesemodus (Fließtext):** Text wird neu umbrochen, mit Blocksatz und Silbentrennung.
- **Nachtmodus:** Farbschemata Hell, Sepia, Dunkel und **Nacht (weiße Schrift auf Schwarz)**.
- **Schriftgröße** 12–40 sp, Schriftart, Zeilenabstand, Seitenrand, Helligkeit, Vollbild.
- **Nachschlagen:** Wort lange drücken (ziehen = mehrere Wörter) → Karte mit
  - deutscher Übersetzung inkl. weiterer Bedeutungen nach Wortart,
  - **englischer Wörterbuch-Definition** mit Aussprache (IPA), Wortart und Beispielsätzen
    (findet auch Grundformen: „running“ → „run“, „studies“ → „study“),
  - 🔊 Aussprechen, ☆ Vokabelliste, „Markieren“, „Kopieren“, „Google“.
- **Vokabelliste:** Nachgeschlagene Wörter werden automatisch mit Übersetzung, Definition und
  dem Satz, in dem sie standen, gespeichert (abschaltbar). Durchsuchbar, antippen = aussprechen,
  lange drücken = löschen, **Export als CSV** (Excel, Google Tabellen, Anki).
  Erreichbar über das Hut-Symbol in der Bibliothek und im Lesemenü.
- **Textmarkierungen:** Auswahl → „Markieren“. Tippen auf eine Markierung öffnet sie wieder
  (dort „Markierung entfernen“).
- **Lesezeichen:** Lesezeichen-Symbol oben im Menü; markierte Seiten tragen ein rotes Band.
- **Inhalt · Lesezeichen · Markierungen:** Listen-Symbol oben im Menü; Eintrag antippen = hinspringen,
  lange drücken = löschen.
- **Vorlesen:** Kopfhörer-Symbol im Menü. Liest ab der aktuellen Seite Satz für Satz vor, hebt den
  Satz hervor und blättert automatisch weiter. Pause, Tempo (0,8×–1,8×) und Stopp in der kleinen
  Leiste unten. Während des Vorlesens regeln die Lautstärketasten die Lautstärke.
- **Bilder & Grafiken** aus dem PDF an der richtigen Stelle im Text; Fußnoten werden erkannt.
- **Bücher scannen:** In der Bibliothek auf „Hinzufügen“ → *Buchseiten fotografieren*. Der
  Dokumentenscanner erkennt die Seitenränder und begradigt automatisch; danach wird der Text
  **auf dem Gerät** erkannt (ML Kit, kein Internet, keine Cloud). Das Ergebnis ist ein normales
  Buch mit allen Funktionen. Alternativ *Fotos aus der Galerie* für bereits aufgenommene Bilder.
  Ein Scan lässt sich jederzeit erweitern: Buch lange drücken → *Seiten anhängen*.
- **Eine Seite aus mehreren Fotos:** Im Scan-Dialog lässt sich einstellen, ob 1, 2 oder 3 Fotos
  eine Buchseite ergeben. Die Teile werden untereinander gesetzt und gemeinsam erkannt — praktisch,
  wenn der Text zu klein ist und du obere und untere Hälfte getrennt fotografierst.
- **Seitenverwaltung** (Buch lange drücken → *Seiten verwalten*): Übersicht aller Seiten mit
  Miniaturbild und erkannter Seitenzahl.
  - Seiten lange drücken zum Auswählen, dann **zu einer Seite zusammenfügen** oder entfernen.
  - Seite antippen, um die **Seitenzahl zu korrigieren** (eine Korrektur ist mit ✎ markiert).
  - **Seiten neu erkennen** liest den Text aus den gespeicherten Fotos noch einmal — sinnvoll
    nach einer neuen Version der App oder nach einer Änderung der Absatz-Einstellung.
  - **Nach Seitenzahl sortieren** bringt die Seiten in die richtige Reihenfolge, auch wenn du
    sie durcheinander fotografiert hast. Seiten ohne erkannte Zahl bleiben hinter ihrem
    bisherigen Vorgänger. Leseposition, Lesezeichen und Markierungen werden danach neu zugeordnet.
- **Abbildungen abends ausblenden:** „Aa“ → *Abbildungen*: Anzeigen, Abdunkeln oder Ausblenden.
  Ausgeblendete Bilder werden zu einem schmalen, dunklen Platzhalter – antippen zeigt das Bild
  trotzdem groß an. Mit *Nur bei dunklen Farben* gilt das automatisch nur in Dunkel/Nacht.
- **Quellen und Fußnoten:** Der kleiner gesetzte Teil am Seitenende wird als Quellenangabe erkannt
  und aus dem Lesefluss genommen. Hochgestellte Verweise im Text sind unterstrichen und antippbar –
  die passende Quelle erscheint dann als Karte von unten (mit Kopieren und Übersetzen).
  Alle Quellen eines Buchs stehen außerdem im Listen-Symbol oben unter *Quellen*.
  Wer sie lieber im Text mitlaufen lässt: „Aa“ → *Fußnoten im Text mitlaufen lassen*.
  Das gilt für PDFs wie für Scans:
  - Verweise werden **echt hochgestellt** und farbig gesetzt; auch Mehrfachzitate (¹˒², ³⁻⁵),
    hochgestellte Klammern und Zitate im Fließtext wie „[12]“ sind antippbar.
  - Fehlt die Fußnote auf der Seite, sucht die App im **Literaturverzeichnis** bzw. in den
    **Anmerkungen** (References, Literatur, Notes, Anmerkungen …).
  - Formeln bleiben Formeln: Ladungen (Ca²⁺), Isotope (¹³C), Potenzen (10⁻³), Einheiten (cm³) und
    tiefgestellte Indizes (H₂O) werden richtig gesetzt, aber nicht als Zitat behandelt.
  - Beim Vorlesen werden Quellennummern übersprungen.
- **Originalansicht** (Knopf „Original“), bei Scans automatisch.
- **Absätze pro Buch:** unter „Aa“ → *Absätze (dieses Buch)*: „Automatisch“ oder „Aus (Fließtext)“
  für PDFs, deren Absätze sich nicht sauber erkennen lassen. Das Buch wird dann neu aufbereitet,
  Stelle, Lesezeichen und Markierungen bleiben erhalten.
- Blättern per Tippen (links/rechts), Wischen oder Lautstärketasten; Mitte = Menü.

## Performance (abgestimmt auf Mittelklasse-Chips wie im XCover7)

- Text wird **einmalig im Hintergrund** extrahiert und auf dem Gerät gespeichert; danach öffnet
  sich das Buch sofort. Man kann schon lesen, während der Rest noch aufbereitet wird.
- Die Aufbereitung läuft auf einem eigenen Thread mit niedrigerer Priorität, damit Blättern
  und Zeichnen immer Vorrang haben.
- Der Seitenumbruch wird pro Buch und Darstellung **gespeichert**: Beim erneuten Öffnen
  (gleiche Schriftgröße/Schrift/Ränder) muss nichts neu berechnet werden.
- Schnelle Silbentrennung ab Android 13, Umbruch im Hintergrund, Seiten werden direkt auf die
  Canvas gezeichnet (keine WebView), Layouts und Bilder gecacht und in Bildschirmgröße gerendert.

## Bauen und installieren (Windows-Laptop → Galaxy XCover7)

1. **Android Studio** installieren: https://developer.android.com/studio
2. ZIP entpacken, in Android Studio **File → Open** → Ordner `PdfLeser` wählen.
   Beim ersten Öffnen lädt Android Studio Gradle und alle Bibliotheken (Internet nötig, einige Minuten).
   Falls gefragt wird, ob Android SDK 35 installiert werden soll: ja.
3. **XCover7 vorbereiten:**
   - Einstellungen → **Telefoninfo → Softwareinformationen** → 7× auf **„Buildnummer"** tippen
     (PIN eingeben) → „Entwicklermodus aktiviert".
   - Einstellungen → **Entwickleroptionen** (ganz unten) → **USB-Debugging** einschalten.
   - Einstellungen → **Sicherheit und Datenschutz → Automatische Sperre**: falls eingeschaltet,
     **ausschalten** – sonst blockiert Samsung die Installation per USB und aus APK-Dateien.
     Nach der Installation kannst du sie wieder einschalten, die App läuft trotzdem.
4. XCover7 per USB-Kabel verbinden, auf dem Handy „USB-Debugging zulassen" bestätigen.
   (Bei Windows fehlt manchmal der Treiber: „Samsung USB Driver for Mobile Phones" von
   developer.samsung.com installieren.)
5. Oben in Android Studio das XCover7 auswählen und auf **▶ Run** klicken – die App wird installiert.

**Ohne Kabel/Debugging:** Build → Build App Bundle(s) / APK(s) → **Build APK(s)**.
Die Datei `app/build/outputs/apk/debug/app-debug.apk` aufs Handy kopieren (z. B. über Google Drive),
in „Eigene Dateien" antippen und „Installation aus dieser Quelle zulassen" bestätigen
(Automatische Sperre muss dafür aus sein, siehe oben).

## Updates ohne Kabel (GitHub)

Die App kann sich selbst aktualisieren. GitHub baut bei jeder Änderung automatisch eine neue
Version; die App meldet sie beim Start („Update verfügbar“) und installiert sie auf Knopfdruck.

### Einmalige Einrichtung (ca. 15 Minuten, am Laptop)

1. Auf **github.com** ein kostenloses Konto anlegen und **GitHub Desktop** installieren
   (desktop.github.com), dort anmelden.
2. GitHub Desktop → *File → Add local repository* → den Ordner `PdfLeser` wählen →
   „create a repository“ → *Create repository* → *Publish repository*.
   **Wichtig:** Haken bei „Keep this code private“ entfernen (öffentlich), sonst kann die App
   die Updates nicht ohne Passwort laden. Deine PDFs und Vokabeln sind nicht im Code – die bleiben auf dem Handy.
3. Signaturschlüssel hinterlegen (damit Android das Update als dieselbe App erkennt):
   - Windows-Taste → „PowerShell“ öffnen → diese Zeile einfügen und Enter:
     `[Convert]::ToBase64String([IO.File]::ReadAllBytes("$env:USERPROFILE\.android\debug.keystore")) | Set-Clipboard`
     (kopiert den Schlüssel in die Zwischenablage)
   - Auf github.com dein Repository öffnen → *Settings → Secrets and variables → Actions →
     New repository secret* → Name: `DEBUG_KEYSTORE`, Inhalt: einfügen → *Add secret*.
4. Reiter *Actions* → „App bauen“ → *Run workflow*. Nach ca. 5 Minuten erscheint rechts unter
   *Releases* die fertige Version (der allererste Lauf direkt nach dem Hochladen schlägt fehl,
   solange der Schlüssel noch fehlt – das ist normal).
5. Ein letztes Mal per Kabel mit ▶ Run installieren. Dann in der App in der Bibliothek oben rechts
   ⋮ → **Update-Quelle festlegen** → `deinname/PdfLeser` eintragen.

### So läuft ein Update danach

1. Neue ZIP entpacken und den **Inhalt** in deinen `PdfLeser`-Ordner kopieren (Dateien ersetzen).
   Den Ordner selbst nicht löschen: Darin liegt der versteckte Ordner `.git`, an dem GitHub Desktop
   das Projekt erkennt. Fehlt er, legt GitHub Desktop eine neue Kopie an und das Update kommt nie an.
2. GitHub Desktop: unten kurz beschreiben (z. B. „Wörterbuch“) → *Commit to main* → *Push origin*.
3. Ca. 5 Minuten warten, App öffnen → „Update verfügbar“ → **Installieren**.
   Beim allerersten Mal fragt Android, ob der PDF Leser Apps installieren darf →
   „Aus dieser Quelle erlauben“ einschalten und zurückgehen.

Hinweise: Samsungs **Automatische Sperre** muss dafür ausgeschaltet bleiben (Einstellungen →
Sicherheit und Datenschutz). Bücher, Vokabeln, Lesezeichen und Einstellungen bleiben bei Updates
erhalten. Meldet Android „App nicht installiert … Konflikt“, wurde mit einem anderen Schlüssel gebaut
(Schritt 3 prüfen). Manuell prüfen: ⋮ → *Nach Updates suchen*.

## Hinweise

- Übersetzung und Wörterbuch brauchen Internet, aber **keine** Google-Übersetzer-App.
  Übersetzt wird über mehrere Dienste nacheinander (translate.googleapis.com, clients5.google.com,
  MyMemory); Definitionen über Free Dictionary API und Wiktionary. Die kostenlosen Google-Endpunkte
  sperren eine IP-Adresse zeitweise, wenn in kurzer Zeit sehr viele Wörter nachgeschlagen werden —
  dann übernimmt der nächste Dienst. Jede Übersetzung wird dauerhaft auf dem Gerät gespeichert,
  bereits nachgeschlagene Wörter funktionieren deshalb auch ohne Internet. Nur der Knopf
  „Google Übersetzer" nutzt die App, falls installiert (sonst öffnet er den Browser).
- Blättern geht auch mit den Lautstärketasten (abschaltbar unter „Darstellung").
- Vorlesen nutzt die Sprachausgabe des Handys. Fehlt eine Stimme, meldet die App das:
  in den Einstellungen nach „Text-in-Sprache“ suchen und Englisch/Deutsch herunterladen.
- Sprache der Übersetzung: Ausgangssprache ist Englisch, Zielsprache Deutsch
  (änderbar in `Translator.kt`, Konstanten `SOURCE` / `TARGET`).
- Bei ungewöhnlich gesetzten PDFs (mehrspaltige Fachartikel, Tabellen) kann die Absatzerkennung
  im Lesemodus Fehler machen – dann hilft die Originalansicht.
- Passwortgeschützte PDFs werden nicht unterstützt.

## Hinweise zum Scannen

- Die Texterkennung läuft vollständig offline auf dem Handy; nur Übersetzung und Wörterbuch
  brauchen Internet.
- Der Dokumentenscanner von Google wird beim ersten Mal über die Play-Dienste nachgeladen
  (einmalig Internet nötig). Klappt das nicht, bietet die App die Galerie-Variante an.
- Fotos werden auf 2200 Pixel lange Kante verkleinert gespeichert — gut lesbar und sparsam.
- Gute Ergebnisse: Seite flach auflegen, gleichmäßiges Licht, kein harter Schatten in der Falz,
  Buch möglichst parallel zur Kamera. Je gerader die Seite, desto sauberer die Absätze.
- Kleingedrucktes am Seitenende verschwindet nur dann aus dem Lesefluss, wenn davor eine
  Fußnotennummer steht. Tabellen oder Bildunterschriften in kleiner Schrift bleiben sichtbar.
- Der Absatz-Modus („Aa“ → Absätze) wirkt bei gescannten Büchern erst nach „Seiten neu erkennen“.
- Nach Updates mit verbesserter Texterkennung werden PDFs beim Öffnen einmal neu aufbereitet;
  gescannte Bücher behalten ihren Text, bis du in der Seitenverwaltung „Seiten neu erkennen“ wählst.
- Abbildungen auf gescannten Seiten werden erkannt und im Lesefluss an der richtigen Stelle
  gezeigt. Klappt das bei einer Seite nicht, hilft der Knopf „Original“.
- Die gedruckte Seitenzahl wird aus der Kopf- oder Fußzeile gelesen, arabisch (12) wie römisch (xiv).
  Fehlt sie oder wird sie falsch gelesen, trägst du sie in der Seitenverwaltung von Hand ein.
- Seitenfotos werden mit 2600 Pixel langer Kante gespeichert; die Texterkennung läuft vorher in
  voller Auflösung, damit auch kleine Schrift sauber erkannt wird.

## Aufbau des Codes

| Datei | Aufgabe |
|---|---|
| `MainActivity.kt` | Bibliothek, Import |
| `ReaderActivity.kt` | Leseansicht, Menüs, Einstellungen, Übersetzungskarte |
| `ReaderPageView.kt` | Zeichnet eine Seite, Tippen & Wortmarkierung |
| `Extractor.kt` | PDF → Absätze/Überschriften/Abbildungen (PDFBox), Disk-Cache |
| `Layouts.kt` | Seitenumbruch (StaticLayout, Hurenkinder/Schusterjungen-Regeln) |
| `ReaderViewModel.kt` | Zustand, Hintergrund-Paginierung, Bild-Cache |
| `PdfPages.kt` | Rendering über Androids PdfRenderer |
| `Notes.kt` | Quellen auflösen: Fußnoten, Literaturverzeichnis, Endnoten |
| `Translator.kt` | Übersetzung (mehrere Dienste, dauerhafter Speicher) |
| `Ocr.kt` | Texterkennung gescannter Seiten (ML Kit) |
| `ScanImport.kt` | Scan-Ablauf: Fotos speichern, erkennen, als Buch ablegen |
| `ScanEditor.kt` | Seiten zusammenfügen, sortieren, löschen, Seitenzahlen |
| `PagesActivity.kt` | Seitenverwaltung gescannter Bücher |
