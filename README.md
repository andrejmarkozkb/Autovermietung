# Standortbestimmung Autovermietung

Dies ist ein einfaches Java Projekt das auf der **Console** läuft. Da wir nicht viel Zeit haben kann ich es nicht zu etwas sehr krassem entwickeln.

## Funktionen

Wenn man das Programm öffnet, erscheint in etwa so ein Menü

```
=== Autovermietung Menü ===
1) Alle Fahrzeuge anzeigen
2) Fahrzeug mieten anhand Kennzeichen
3) Fahrzeug zurückgeben anhand Kennzeichen
0) Beenden
Auswahl:
```
> Alle Menüs in diesem Projekt sind nur ganz simple gestaltet da ich nicht viel Zeit habe
Hier habe ich diese 3 Funktionen erklärt (Die 4. ist selbsterklärend)
### Alle Fahrzeuge Anzeigen
Am Anfang werden alle vorhandenen Fahrzeuge als Objekte erstellt und ein einer **ArrayList** gespeichert. Die erste Option soll einfach eine List mit allen Fahrzeugen ausprinten. Bei mir printet die Methode aber auch alle **Attribute** der Fahrzeuge aus:

- **Name**
- **Kennzeichen**
- **Sitzplätze**
- **Tagesmietpreis** (`30 + anzahlSitzplätze * 5`)
- **Versicherungsprämie**  (`200 + anzahlSitzplätze * 0.05`)
- **Mietstatus** (`true/false`)

Nachdem man alle vorhanden Fahrzeuge hinzugefügt hat und man die ganze Liste ausgibt sieht es in der **Console** etwa so aus
```
=== Liste aller Fahrzeuge ===
1. Name: Audi            Kennzeichen: 12345H          Sitzplätze: 6        Tagesmietpreis: 60.00 Fr.          Versicherungsprämie: 200.30 Fr.          Rent Status: false       
2. Name: BMW             Kennzeichen: JSK2S98         Sitzplätze: 4        Tagesmietpreis: 50.00 Fr.          Versicherungsprämie: 200.20 Fr.          Rent Status: true        
3. Name: Volkswagen      Kennzeichen: WU819IS         Sitzplätze: 6        Tagesmietpreis: 60.00 Fr.          Versicherungsprämie: 200.30 Fr.          Rent Status: true        
4. Name: Toyota          Kennzeichen: PO429SN         Sitzplätze: 4        Tagesmietpreis: 50.00 Fr.          Versicherungsprämie: 200.20 Fr.          Rent Status: false    
```

### Fahrzeug mieten anhand Kennzeichen
Wenn man diese Option auswählt, fragt das Programm nach einer Eingabe. Man soll das **Kennzeichen** des Autos eingeben, das man Mieten will. Falls man ein Vorhandenes eingibt hat es drei möglichkeiten:

- Falls das Auto noch nicht gemietet ist, wird die Variable `rentStatus` auf `true` gesetzt und es kommt eine Meldung `Das Fahrzeug *fahrzeugName* wurde erfolgreich gemietet!` und somit wird das Fahrzeug gemietet.
- Falls das Auto schon gemietet ist, als `rentStatus` ist *schon* auf `true` gesetzt, kommt eine Meldung `Dieses Fahrzeug ist schon vermietet!` und mit den **Attributen** passiert nichts.
- Falls es das gewünschte Kennzeichen nicht gibt, kommt eine Meldung `Dieses Kennzeichen ist nicht vorhanden!` und man wird zum Startmenü geschickt


### Fahrzeug zurückgeben anhand Kennzeichen
Der Code von dieser Funktion ist sehr ähnlich als der Code der **Mietfunktion**, jedoch wird die Variable `rentStatus` jeweils auf `false` gesetzt. Die Meldungen `Dieses Fahrzeug ist nicht vermietet` und `Dieses Kennzeichen ist nicht vorhanden!`` gibt es auf, falls die Fälle auftreten


## Schwierigkeiten
Ich hatte fast keine Schwierigkeiten bei dieser **Standortbestimmung**, ausser bei zwei Sachen.

- Ich habe Vergessen was **Interfaces** sind und darum musste ich in den Aufgaben nachschauen. Das war simple und danach wusste ich es auch wieder
- Was **JUnit Tests** sind habe ich auch vergessen, aber ich schaute auch in den Aufgaben von vorher und danach war es auch fast selbsterklärend. Jedoch wurde es am Anfang nicht richtig in meine **Test Klasse** importiert aber da habe ich Fabian gefragt und danach funktionierte auch das
