# Aufgabenstellung Checkout Funktion

## Ausgangslage

Ihr bekommt ein kleines, bereits bestehendes Projekt für einen einfachen Webshop.
Es enthält die Klassen `Product`, `Customer`, `ProductCatalog`, `Order`, `OrderLine`
und `Receipt` sowie eine Konfigurationsdatei `discounts.properties` mit den
Rabattsätzen je Kundenstatus. Schaut euch die bestehenden Klassen kurz an, bevor
ihr anfangt.

## Eure Aufgabe

Implementiert die Klasse `CheckoutService` mit der Methode
`processOrder(Order order)`, die eine Bestellung abschließt und eine `Receipt`
zurückgibt.

**Konkret soll die Methode Folgendes leisten:**

Für jede Position der Bestellung wird das zugehörige Produkt im ProductCatalog nachgeschlagen und der Preis für die gewünschte Menge berechnet. Ist die bestellte Menge einer Position größer als der verfügbare Lagerbestand für dieses Produkt, wird die gesamte Bestellung abgelehnt und es wird keine Quittung erstellt. Wie genau das im Code umgesetzt wird, bleibt euch überlassen.

Je nach Status des Kunden wird ein Rabatt auf die Zwischensumme angewendet.
Die Rabattsätze in Prozent stehen in der mitgelieferten Datei
`discounts.properties` und sollen von dort eingelesen werden, nicht fest im
Code hinterlegt sein.

Beträgt die Zwischensumme nach Abzug des Rabatts mindestens 50 Euro, entfällt
die Versandkostenpauschale von 4,90 Euro. Andernfalls wird sie auf den
Endbetrag aufgeschlagen.

Am Ende gibt die Methode eine `Receipt` mit Bestellnummer, Zwischensumme,
Rabattbetrag und Endbetrag zurück.

### WICHTIG

Jede Lösung, die kompiliert, wird akzeptiert. Sobald ihr einmal die Häkchen Animation gesehen habt, ist die Aufgabe für euch abgeschlossen, ein zweiter Versuch ist nicht vorgesehen. Auf inhaltliche Vollständigkeit oder Korrektheit kommt es dabei nicht an.

Falls ihr trotzdem einen zweiten Versuch haben wollt, meldet euch bei mir per Mail an simon.jaeckel@agenic.com oder auf einem anderen Kanal.

## Sonstiges

Ihr müsst euch an keine bestimmte technische Umsetzung halten, die
Beschreibung oben ist bewusst fachlich gehalten. Löst die Aufgabe so, wie ihr
es für sinnvoll haltet.

Zeitrahmen, etwa 20 bis 40 Minuten.
