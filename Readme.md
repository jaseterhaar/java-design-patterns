# Java Design Patterns

Een leerproject waarin ik de 23 Gang of Four (GoF) design patterns bestudeer en implementeer met **Java 25, Maven en JUnit 5**.

De oefeningen volgen de [94-daagse roadmap](Roadmap.md), verdeeld over drie categorieën:

- **Creational:** objectcreatie.
- **Structural:** structuur en samenstelling van objecten.
- **Behavioral:** gedrag en communicatie tussen objecten.

## Creational Patterns

### Factory Method ✅

**Doel:** objectcreatie scheiden van de algemene verwerkingslogica.

Factory Method definieert een creatiemethode in een Creator, waarbij subklassen bepalen welk concreet Product wordt aangemaakt.

**Vier rollen:**
- Product: gemeenschappelijke interface.
- Concrete Product: specifieke implementatie.
- Creator: definieert de Factory Method en eventueel de algemene workflow.
- Concrete Creator: bepaalt welk Product wordt aangemaakt.

**Belangrijkste SOLID-principes:**
- Open/Closed Principle (OCP).
- Dependency Inversion Principle (DIP).

**Voordelen:** uitbreidbaar, minder koppeling aan concrete implementaties en goed testbaar.

**Nadelen:** extra klassen, overerving en mogelijk onnodige complexiteit.

**Oefeningen:** notificaties, documentexport, betalingen en verzendingen.

**Belangrijkste inzicht:** Factory Method gaat niet om het vermijden van `new`, maar om het delegeren van de keuze welk concreet object wordt aangemaakt.

### Abstract Factory ✅

**Doel:** families van samenhangende objecten creëren zonder afhankelijk te zijn van concrete implementaties.

Abstract Factory definieert een interface waarmee verschillende productfamilies kunnen worden aangemaakt. Elke Concrete Factory levert producten die bij elkaar horen.

**Vijf rollen:**
- **Abstract Factory:** definieert methoden voor het aanmaken van producten.
- **Concrete Factory:** maakt een specifieke productfamilie.
- **Abstract Product:** gemeenschappelijke interface per producttype.
- **Concrete Product:** specifieke implementatie van een product.
- **Client:** gebruikt uitsluitend de abstracte interfaces.

**Belangrijkste SOLID-principes:**
- **Open/Closed Principle (OCP):** nieuwe productfamilies toevoegen zonder de Client te wijzigen.
- **Dependency Inversion Principle (DIP):** afhankelijkheid van interfaces in plaats van concrete klassen.
- **Single Responsibility Principle (SRP):** objectcreatie en applicatielogica gescheiden houden.

**Voordelen:** consistente productfamilies, uitbreidbaarheid, minder koppeling en betere testbaarheid.

**Nadelen:** meer interfaces en klassen; nieuwe producttypen toevoegen vereist aanpassingen aan alle concrete factories.

**Verschil met Factory Method:**
- **Factory Method:** laat doorgaans subklassen bepalen welk concreet product wordt aangemaakt (overerving).
- **Abstract Factory:** maakt families van gerelateerde producten aan via een gemeenschappelijke factory-interface (compositie).

**Oefeningen:** UI-thema's, cloudproviders, internationale betalingen, verzendingen en messaging.

**Belangrijkste inzicht:** Abstract Factory draait niet om het vermijden van `new`, maar om het creëren van samenhangende productfamilies zonder de Client afhankelijk te maken van concrete implementaties.

## Tests uitvoeren

```bash
mvn test
```

## Voortgang

**7 van 94 reguliere oefendagen afgerond**, plus:
- 2 extra Factory Method-oefeningen.
- 4 extra Abstract Factory-oefeningen.