# Implementatieplan – SDMW-App

**Versie:** 1.0  
**Datum:** 17 mei 2026  
**Auteurs:** Stefan Stojkovic & Jelle Thijs  
**Team:** JustDoIT  
**Opdrachtgever:** Sport en Defensie Maken Weerbaar  
**Status:** Definitief

---

## Inhoudsopgave

1. [Inleiding](#1-inleiding)
2. [Probleemstelling](#2-probleemstelling)
3. [Doelstelling](#3-doelstelling)
4. [Scope](#4-scope)
5. [Stakeholders](#5-stakeholders)
6. [Communicatiestrategie](#6-communicatiestrategie)
7. [Technische vereisten](#7-technische-vereisten)
8. [Implementatiestappen](#8-implementatiestappen)
9. [Tijdlijn en planning](#9-tijdlijn-en-planning)
10. [Verificatie en testen](#10-verificatie-en-testen)
11. [Productieomgeving](#11-productieomgeving)
12. [Risico's en oplossingen](#12-risicos-en-oplossingen)
13. [Troubleshooting](#13-troubleshooting)
14. [Evaluatie en acceptatiecriteria](#14-evaluatie-en-acceptatiecriteria)
15. [Beheer en nazorg](#15-beheer-en-nazorg)
16. [Database configuratie instellen](#16-database-configuratie-instellen)
17. [Slot](#17-slot)

---

## 1. Inleiding

Dit implementatieplan gaat over de SDMW-app die wij voor BP3 hebben gemaakt.  
In dit document staat hoe de app is opgezet, welke functies erin zitten en hoe de app getest en gebruikt kan worden.

De SDMW-app is bedoeld om gebruikers informatie te geven over SDMW. Gebruikers kunnen in de app informatie lezen, events bekijken, eventdetails openen, hun profiel bekijken en hun groep bekijken.

Voor beheerders is er ook een adminpagina. Via deze adminpagina kunnen onderdelen zoals events en groepen beheerd worden.

Dit document is bedoeld voor de beoordeling van BP3 en voor mensen die willen weten hoe de app gestart, getest en later verder verbeterd kan worden.

---

## 2. Probleemstelling

Voor SDMW is het handig als informatie en events op één centrale plek beschikbaar zijn. Zonder app moet een gebruiker op verschillende plekken zoeken naar informatie. Dat kan onduidelijk zijn, vooral voor iemand die SDMW nog niet kent.

Ook is het handig als beheerders op een simpele manier onderdelen kunnen beheren, zoals events en groepen.

Daarom hebben wij een mobiele app gemaakt waarin de belangrijkste informatie en functies op één plek staan. De gebruiker moet snel kunnen begrijpen waar de app voor is en makkelijk door de schermen kunnen gaan.

---

## 3. Doelstelling

Het doel van de implementatie is dat de SDMW-app werkend geopend kan worden in Android Studio of op een Android-emulator.

De gebruiker moet de volgende functies kunnen gebruiken:

- SDMW-informatie bekijken;
- inloggen of registreren;
- profiel bekijken;
- events bekijken;
- eventdetails openen;
- groep bekijken;
- uitloggen.

De admin moet de volgende functies kunnen gebruiken:

- adminpagina openen;
- events beheren;
- groepen bekijken;
- nieuwe groep toevoegen;
- melding krijgen dat een groep is opgeslagen.

De implementatie is geslaagd als de app zonder crash start en de belangrijkste schermen en knoppen werken zoals bedoeld.

---

## 4. Scope

### In scope

Binnen deze implementatie vallen:

- Android-applicatie bouwen in Kotlin;
- laadscherm met SDMW-logo;
- informatiescherm over SDMW;
- inloggen en registreren;
- profielscherm;
- eventoverzicht;
- eventdetailpagina;
- groepscherm;
- adminpagina;
- nieuwe groep toevoegen;
- melding bij het opslaan van een groep;
- navigatie via de onderste navigatiebalk;
- usabilitytest met een gebruiker zonder informatica-achtergrond.

### Buiten scope

Buiten deze implementatie vallen:

- iOS-versie van de app;
- publicatie in de Google Play Store;
- volledige productieomgeving;
- volledige beveiligingsaudit;
- echte livegang bij SDMW;
- uitgebreide beheeromgeving voor echte SDMW-medewerkers.

---

## 5. Stakeholders

| Naam / groep | Rol | Verantwoordelijkheid |
|---|---|---|
| Stefan Stojkovic | Ontwikkelaar / tester | Front-end, schermen, usabilitytest en documentatie |
| Jelle Thijs | Ontwikkelaar | Backend / technische ondersteuning binnen het project |
| JustDoIT | Projectteam | Ontwikkelen van de SDMW-app |
| SDMW-gebruikers | Eindgebruikers | Gebruiken van de app voor informatie, events en groep |
| Admin / beheerder | Beheerder | Events en groepen beheren |
| Docenten AdA | Beoordelaars | Beoordelen van BP3 en de opgeleverde documenten |

---

## 6. Communicatiestrategie

Tijdens het project is er vooral binnen het team gecommuniceerd. De communicatie ging over taken, voortgang, fouten en verbeteringen aan de app.

| Moment | Wat wordt besproken | Met wie | Kanaal |
|---|---|---|---|
| Start project | Verdeling van taken en eerste ideeën | Team JustDoIT | School / Discord |
| Tijdens ontwikkeling | Voortgang, problemen en code | Team JustDoIT | Discord / GitHub |
| Tijdens testen | Feedback op app en schermen | Tester / team | Usabilitytest |
| Voor inlevering | Controleren van documenten en app | Team / docent | School / Brightspace |
| Na feedback | Verbeterpunten verwerken | Team JustDoIT | Discord / GitHub |

---

## 7. Technische vereisten

### Hardware

Voor het openen en testen van de app is nodig:

- laptop of pc;
- Android-emulator of Android-telefoon;
- voldoende opslagruimte;
- internetverbinding als externe data nodig is.

### Software

Voor de ontwikkeling is nodig:

- Android Studio;
- Kotlin;
- Gradle;
- Android SDK;
- GitHub of zip-bestand van het project.

### Project openen

Het project moet geopend worden in Android Studio. Daarna moet Gradle gesynchroniseerd worden. Als alles goed staat, kan de app gestart worden via een emulator of Android-apparaat.

Stappen:

1. Open Android Studio.
2. Kies **Open**.
3. Selecteer de projectmap van de SDMW-app.
4. Wacht tot Gradle klaar is met synchroniseren.
5. Kies een emulator of aangesloten Android-telefoon.
6. Klik op **Run** om de app te starten.

---

## 8. Implementatiestappen

### Fase 1: Voorbereiding

In de eerste fase is de basis van het project opgezet. Hierbij is gekeken naar welke schermen nodig waren en hoe de gebruiker door de app moest gaan.

Uitgevoerde onderdelen:

- Projectstructuur opgezet in Android Studio.
- Basisnavigatie bepaald.
- Schermen verdeeld binnen het team.
- Kleuren en stijl afgestemd op de SDMW-app.
- Benodigde schermen bepaald op basis van het ontwerp.

### Fase 2: Ontwikkeling van schermen

In deze fase zijn de belangrijkste schermen van de app gemaakt. Deze schermen zorgen ervoor dat de gebruiker de app kan gebruiken en door de functies heen kan gaan.

Gemaakte schermen:

- laadscherm met SDMW-logo;
- informatiescherm “Wat is SDMW”;
- login- en registratiescherm;
- profielscherm;
- eventoverzicht;
- eventdetailpagina;
- groepscherm;
- adminpagina;
- nieuwe groep-scherm.

### Fase 3: Functionaliteiten toevoegen

Na het maken van de schermen zijn de knoppen en navigatie gekoppeld. Hierdoor kan de gebruiker echt door de app heen klikken.

Toegevoegde functionaliteiten:

- navigatie tussen schermen;
- knoppen gekoppeld aan de juiste pagina’s;
- events zichtbaar gemaakt in een overzicht;
- eventdetails zichtbaar gemaakt;
- profielpagina zichtbaar gemaakt;
- groepspagina zichtbaar gemaakt;
- adminpagina toegevoegd;
- nieuwe groep toevoegen toegevoegd;
- toastmelding toegevoegd bij opslaan van een groep;
- uitloggen toegevoegd.

### Fase 4: Testen

In de testfase is gecontroleerd of de app goed opent en of de belangrijkste onderdelen werken.

Uitgevoerde controles:

- app gestart op emulator;
- schermen gecontroleerd;
- navigatie gecontroleerd;
- knoppen getest;
- uitloggen getest;
- usabilitytest uitgevoerd met Natalia;
- feedback verwerkt in bevindingen en aanbevelingen.

---

## 9. Tijdlijn en planning

| Fase | Activiteit | Periode |
|---|---|---|
| Voorbereiding | Project opzetten en schermen bedenken | Begin BP3 |
| Ontwerp | Wireframes, sitemap en prototype maken | Ontwerpfase |
| Realisatie | Android-app bouwen | Realisatiefase |
| Testen | App controleren en usabilitytest uitvoeren | Eind realisatiefase |
| Documentatie | Quickguide, usabilitytest en implementatieplan maken | Voor inlevering |
| Afronding | Laatste checks en inleveren | Eind BP3 |

### Mijlpalen

Tijdens het project zijn de volgende mijlpalen behaald:

- Project gestart in Android Studio.
- Basisnavigatie gemaakt.
- SDMW-informatiescherm toegevoegd.
- Login- en registratiescherm toegevoegd.
- Events en eventdetails toegevoegd.
- Profiel en groep toegevoegd.
- Adminpagina toegevoegd.
- Nieuwe groep toevoegen toegevoegd.
- Uitloggen toegevoegd.
- Usabilitytest uitgevoerd.
- Documentatie afgerond.

---

## 10. Verificatie en testen

Tijdens de implementatie is gecontroleerd of de app goed opent en of de belangrijkste functies werken.

### Verificatiestappen

| Onderdeel | Controle |
|---|---|
| App starten | De app opent met het laadscherm |
| SDMW-info | Het informatiescherm wordt getoond |
| Login / registratie | Gebruiker komt op het inlogscherm |
| Profiel | Profielpagina is zichtbaar |
| Events | Events worden in een lijst getoond |
| Eventdetails | Eventinformatie opent na klikken |
| Groep | Groepsleden worden getoond |
| Adminpagina | Admin ziet beheerknoppen |
| Nieuwe groep | Groep kan worden opgeslagen met toastmelding |
| Uitloggen | Gebruiker kan uitloggen |

### Testscenario’s

#### Scenario 1: App openen

**Actie:** De gebruiker opent de app.  
**Verwacht resultaat:** De app toont eerst het laadscherm en daarna de informatiepagina.

#### Scenario 2: SDMW-informatie bekijken

**Actie:** De gebruiker bekijkt het scherm “Wat is SDMW”.  
**Verwacht resultaat:** De gebruiker ziet uitleg over SDMW en video’s.

#### Scenario 3: Inloggen of registreren

**Actie:** De gebruiker klikt op “Meld je aan”.  
**Verwacht resultaat:** De gebruiker komt op het inlogscherm en ziet velden voor gebruikersnaam en wachtwoord.

#### Scenario 4: Events bekijken

**Actie:** De gebruiker klikt op “Events”.  
**Verwacht resultaat:** De gebruiker ziet een lijst met events.

#### Scenario 5: Eventdetails openen

**Actie:** De gebruiker klikt op een event.  
**Verwacht resultaat:** De gebruiker ziet programma, locatie, praktische info en beschrijving.

#### Scenario 6: Profiel bekijken

**Actie:** De gebruiker klikt op “Profiel”.  
**Verwacht resultaat:** De gebruiker ziet haar profiel, badges, eigen events en contactinformatie.

#### Scenario 7: Groep bekijken

**Actie:** De gebruiker klikt op “Groep”.  
**Verwacht resultaat:** De gebruiker ziet het scherm “Mijn Groep” met groepsleden.

#### Scenario 8: Adminpagina bekijken

**Actie:** De admin opent de adminpagina.  
**Verwacht resultaat:** De admin ziet knoppen voor nieuwe event, alle events, nieuwe groep en alle groepen.

#### Scenario 9: Nieuwe groep toevoegen

**Actie:** De admin klikt op “Nieuwe groep”, controleert of vult de groepscode en unieke code in en klikt op “Opslaan”.  
**Verwacht resultaat:** Er verschijnt een melding dat de groep is opgeslagen.

#### Scenario 10: Uitloggen

**Actie:** De gebruiker klikt op “Uitloggen”.  
**Verwacht resultaat:** De gebruiker wordt uitgelogd en komt terug bij het inlogscherm.

---

## 11. Productieomgeving

De app is getest in een ontwikkelomgeving met Android Studio en een Android-emulator. Voor een echte productieomgeving moet de app later verder klaargemaakt worden.

Voor productie zijn later nog deze dingen nodig:

- release-build maken;
- app testen op meerdere Android-apparaten;
- database of API definitief instellen;
- beveiliging controleren;
- foutmeldingen verbeteren;
- eventueel publiceren via een distributiekanaal.

In deze BP3-versie is de app vooral bedoeld als werkende realisatie voor school en om de belangrijkste functies te demonstreren.

---

## 12. Risico's en oplossingen

| Risico | Gevolg | Oplossing |
|---|---|---|
| App start niet | Gebruiker kan de app niet testen | Gradle opnieuw syncen en emulator controleren |
| Knop werkt niet | Gebruiker loopt vast | Knop opnieuw koppelen in de code |
| Testdata is niet duidelijk | Gebruiker snapt informatie minder goed | Duidelijkere testdata gebruiken |
| Groepscode is onduidelijk | Gebruiker weet niet wat de code betekent | Korte uitleg toevoegen bij groepscode |
| Importeer bestand is onduidelijk | Gebruiker weet niet welk bestand nodig is | Extra uitleg of voorbeeld toevoegen |
| Tekst is te lang | Gebruiker leest minder goed | Tekst korter en overzichtelijker maken |
| Adminfunctie is te technisch | Normale gebruiker snapt het niet | Adminfuncties simpel benoemen |
| Databaseconfig ontbreekt | App kan geen databaseverbinding maken | `DatabaseConfig.kt` aanmaken op basis van `DatabaseConfigExample.kt` |

---

## 13. Troubleshooting

### Probleem: App start niet

**Mogelijke oorzaak:** Gradle is nog niet goed gesynchroniseerd of emulator staat niet goed aan.  
**Oplossing:** Sync Gradle opnieuw en start de emulator opnieuw.

### Probleem: Knop doet niets

**Mogelijke oorzaak:** De knop is nog niet goed gekoppeld aan een actie.  
**Oplossing:** Controleer de Kotlin-code en de id van de knop.

### Probleem: Scherm opent niet

**Mogelijke oorzaak:** Navigatie naar het scherm is niet goed gekoppeld.  
**Oplossing:** Controleer de navigatie of de intent/fragmentwissel.

### Probleem: Groep wordt niet zichtbaar

**Mogelijke oorzaak:** De groep wordt alleen opgeslagen als melding/demo-flow of nog niet volledig opgehaald uit opslag.  
**Oplossing:** Later opslag/database koppelen zodat toegevoegde groepen ook terug te zien zijn in het overzicht.

### Probleem: Gebruiker snapt “Importeer bestand” niet

**Mogelijke oorzaak:** Er staat nog geen uitleg bij welk bestand nodig is.  
**Oplossing:** Voeg een korte uitleg of voorbeeld toe.

### Probleem: Databaseverbinding werkt niet

**Mogelijke oorzaak:** Het bestand `DatabaseConfig.kt` bestaat niet of de gegevens zijn niet goed ingevuld.  
**Oplossing:** Maak `DatabaseConfig.kt` aan op basis van `DatabaseConfigExample.kt` en vul de juiste host, database, gebruikersnaam en wachtwoord in.

---

## 14. Evaluatie en acceptatiecriteria

De implementatie is geslaagd als:

- de app zonder crash opent;
- de gebruiker SDMW-informatie kan bekijken;
- de gebruiker kan inloggen of registreren;
- de gebruiker events kan vinden;
- de gebruiker eventdetails kan openen;
- de gebruiker haar profiel kan bekijken;
- de gebruiker haar groep kan bekijken;
- de adminpagina bereikbaar en begrijpelijk is;
- de admin een nieuwe groep kan toevoegen;
- er een melding verschijnt na het opslaan van een groep;
- de gebruiker kan uitloggen;
- de navigatie voor de gebruiker duidelijk genoeg is.

Uit de usabilitytest met Natalia kwam naar voren dat de app grotendeels duidelijk is. De belangrijkste functies waren te vinden. Wel kunnen sommige onderdelen nog extra uitleg gebruiken, zoals badges, groepen en “Importeer bestand”.

---

## 15. Beheer en nazorg

Na de eerste implementatie kan de app verder verbeterd worden. Hierbij kan vooral gekeken worden naar de feedback uit de usabilitytest.

Mogelijke verbeteringen:

- korte uitleg toevoegen bij badges;
- uitleg toevoegen bij groepsleden;
- uitleg toevoegen bij “Importeer bestand”;
- tekst op het SDMW-informatiescherm korter maken;
- betere testdata gebruiken;
- groepen echt opslaan en terugtonen in “Alle groepen”;
- app testen op echte Android-telefoons;
- foutmeldingen duidelijker maken;
- adminfuncties verder uitbreiden.

Voor beheer is het belangrijk dat de code overzichtelijk blijft en dat nieuwe functies eerst getest worden voordat ze in de app worden gezet.

---

## 16. Database configuratie instellen

Voor de databaseverbinding gebruikt de app een apart configuratiebestand. Dit bestand staat niet standaard met echte gegevens in de repository, omdat databasegegevens zoals gebruikersnaam en wachtwoord privé moeten blijven.

In de map `com.justdoit.sdmwapp` staat een voorbeeldbestand:

`DatabaseConfigExample.kt`

Dit bestand laat zien welke gegevens ingevuld moeten worden.

### Stap 1: Maak een nieuw bestand aan

Maak in dezelfde map een nieuw Kotlin-bestand aan met de naam:

`DatabaseConfig.kt`

### Stap 2: Kopieer de inhoud van het voorbeeldbestand

Kopieer de inhoud van `DatabaseConfigExample.kt` naar `DatabaseConfig.kt`.

### Stap 3: Vul de echte databasegegevens in

Pas daarna de voorbeeldwaarden aan naar de echte gegevens van de database.

Voorbeeld:

```kotlin
package com.justdoit.sdmwapp

object DatabaseConfig {
    const val URL = "jdbc:mysql://HOST:3306/DATABASE?useSSL=false&connectTimeout=5000&socketTimeout=5000"
    const val USERNAME = "YOUR_USERNAME"
    const val PASSWORD = "YOUR_PASSWORD"
}
```

Vervang hierbij:

- `HOST` door de hostnaam of het IP-adres van de database;
- `DATABASE` door de naam van de database;
- `YOUR_USERNAME` door de gebruikersnaam;
- `YOUR_PASSWORD` door het wachtwoord.

### Stap 4: Controleer of de bestandsnaam klopt

Let goed op dat het echte bestand `DatabaseConfig.kt` heet en dat het object in dat bestand ook `DatabaseConfig` heet.

De app gebruikt namelijk `DatabaseConfig` om verbinding te maken met de database. Als dit bestand ontbreekt of verkeerd heet, kan de app geen verbinding maken met de database.

### Stap 5: Databasegegevens niet uploaden

Het bestand `DatabaseConfig.kt` bevat privégegevens. Daarom moet dit bestand niet worden geüpload naar GitHub. Alleen `DatabaseConfigExample.kt` wordt meegestuurd als voorbeeld voor andere ontwikkelaars.

---

## 17. Slot

Dit implementatieplan beschrijft hoe de SDMW-app is opgezet, getest en verder beheerd kan worden. De app is in deze versie goed genoeg om de belangrijkste functies te demonstreren voor BP3.

De feedback uit de usabilitytest helpt om de app later nog duidelijker en gebruiksvriendelijker te maken. Vooral onderdelen zoals badges, groepen en “Importeer bestand” kunnen later nog beter uitgelegd worden.

Voor nu laat de app zien dat de belangrijkste schermen en functies aanwezig zijn en dat de gebruiker door de app kan navigeren.
