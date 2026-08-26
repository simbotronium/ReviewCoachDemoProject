# Aufgabenstellung Rückerstattung

## Ausgangslage

Das Projekt aus der ersten Aufgabe wurde um eine Bestellhistorie erweitert.
Ihr bekommt zusätzlich die Klassen `PlacedOrder`, `OrderStore` und
`RefundConfirmation` sowie die bereits bekannten Klassen `Customer` und
`Receipt`, dazu eine Konfigurationsdatei `refunds.properties` mit den
Bearbeitungsgebühren je Kundenstatus. Schaut euch die neuen Klassen kurz an,
bevor ihr anfangt.

## Eure Aufgabe

Implementiert die Klasse `RefundService` mit der Methode
`processRefund(String orderId, String reason)`, die eine bereits
abgeschlossene Bestellung zurückerstattet und eine `RefundConfirmation`
zurückgibt.

Konkret soll die Methode Folgendes leisten.

Die ursprüngliche Bestellung wird über den `OrderStore` anhand der orderId
nachgeschlagen. Ist die Bestellnummer unbekannt, wird keine Rückerstattung
durchgeführt.

Vom Rückerstattungsbetrag, der dem Endbetrag der ursprünglichen Bestellung
entspricht, wird je nach Status des Kunden eine Bearbeitungsgebühr in Prozent
abgezogen. Die Sätze stehen in der mitgelieferten Datei `refunds.properties`
und sollen von dort eingelesen werden, nicht fest im Code hinterlegt sein.

Lautet der übergebene Grund "DEFECT", entfällt die Bearbeitungsgebühr
vollständig, unabhängig vom Kundenstatus.

Beträgt der Rückerstattungsbetrag vor Abzug der Gebühr mindestens 100 Euro,
wird die Bearbeitungsgebühr zusätzlich auf höchstens 10 Euro gedeckelt.

Jede verarbeitete Rückerstattung wird als eine Zeile an die Datei
`refunds.log` angehängt, mit mindestens Bestellnummer, Grund und
Nettoerstattungsbetrag.

Am Ende gibt die Methode eine `RefundConfirmation` mit Bestellnummer,
Rückerstattungsbetrag, Gebühr und Nettoerstattungsbetrag zurück.

## Sonstiges

Ihr müsst euch an keine bestimmte technische Umsetzung halten, die
Beschreibung oben ist bewusst fachlich gehalten. Löst die Aufgabe so, wie ihr
es für sinnvoll haltet.

Zeitrahmen, etwa 30 bis 45 Minuten.
