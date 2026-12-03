## 1. Onormaliserat underlag

Filmuthyrningen sparar sina uthyrningar i ett enda kalkylblad där all information ligger samlad i en tabell:

| uthyrningsnummer | datum | kunduppgifter | filmtitel | speltid |
| :--- | :--- | :--- | :--- | :--- |
| 101 | 2026-11-01 | Anna Berg, anna@example.com, 070-1111111 | Stjärnresan | 119 min |
| 102 | 2026-11-02 | Erik Lind, erik@example.com, 070-2222222 | Månjakten | 99 min |
| 103 | 2026-11-05 | Anna Berg, anna@example.com, 070-1111111 | Månjakten | 99 min |

### Problem i ursprungsdatan
Flera uppgifter i samma ruta: Kolumnen kunduppgifter blandar namn, e-post och telefonnummer. Det gör det svårt att söka på eller ändra en enskild uppgift.  
Samma fakta upprepas: Uppgifter om Anna Berg och filmen Månjakten skrivs om på flera olika rader.  
Krångligt att ändra: Om Anna byter telefonnummer måste det ändras på flera ställen. Missar man en rad stämmer inte uppgifterna längre.  
Data försvinner vid radering: Om uthyrning 101 tas bort försvinner all information om filmen Stjärnresan helt ur tabellen.
---

## 2. Steg 1 – Dela upp sammansatta celler

För att uppfylla första normalformen delar vi upp kolumnen `kunduppgifter` så att varje cell bara innehåller **ett enda atomärt värde**. Samtidigt väljer vi `uthyrningsnummer` som primärnyckel (PK) eftersom varje rad avser en unik uthyrning.

| uthyrningsnummer (PK) | datum | kund_namn | epost | telefon | filmtitel | speltid |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 101 | 2026-11-01 | Anna Berg | anna@example.com | 070-1111111 | Stjärnresan | 119 min |
| 102 | 2026-11-02 | Erik Lind | erik@example.com | 070-2222222 | Månjakten | 99 min |
| 103 | 2026-11-05 | Anna Berg | anna@example.com | 070-1111111 | Månjakten | 99 min |

Varje kolumn innehåller nu en tydlig typ av data, vilket gör det möjligt att filtrera på exempelvis e-postadress eller uppdatera telefonnummer separat.

---

## 3. Steg 2 - Bryt ut kunduppgifter till en egen tabell

Namn, e-post och telefon hör till själva kunden och inte till uthyrningen. Därför flyttar vi dem till en egen kundtabell.

Varje kund får ett eget unikt kund_id som primärnyckel, men vi låter även e-posten vara unik eftersom den användes för att känna igen kunden från början.

### Tabell: `kund`

| kund_id (PK) | namn | epost (UNIQUE) | telefon |
| :--- | :--- | :--- | :--- |
| 1 | Anna Berg | anna@example.com | 070-1111111 |
| 2 | Erik Lind | erik@example.com | 070-2222222 |

Kundinformation lagras nu på ett enda ställe. Om Anna Berg byter telefonnummer behöver vi bara uppdatera raden med `kund_id = 1` i tabellen `kund`.

---

## 4. Steg 3 – Bryt ut filmuppgifter till en egen tabell

På samma sätt hör `filmtitel` och `speltid` ihop och beskriver en **film**, inte uthyrningen. Vi bryter ut dessa till en egen tabell (`film`) med ett automatiskt genererat `film_id` som primärnyckel (PK) och låter `filmtitel` vara unik ( `UNIQUE` ) enligt förutsättningarna.

I tabellen `uthyrning` ersätter vi `filmtitel` och `speltid` med en främmande nyckel (`film_id`). Nu innehåller `uthyrning` enbart information om själva uthyrningstillfället (`uthyrningsnummer`, `datum`) samt kopplingarna till vilken kund som hyrt vilken film.

### Tabell: `film`

| film_id (PK) | filmtitel (UNIQUE) | speltid |
| :--- | :--- | :--- |
| 1 | Stjärnresan | 119 min |
| 2 | Månjakten | 99 min |

Filminformation lagras endast en gång. Om vi raderar en uthyrning finns filmen fortfarande kvar i registret, och vi slipper duplicerad data.

---

## Färdig databasstruktur

Databasen är nu uppdelad i tre normaliserade tabeller utan redundans:

### Tabell: `kund`

| kund_id (PK) | namn | epost (UNIQUE) | telefon |
| :--- | :--- | :--- | :--- |
| 1 | Anna Berg | anna@example.com | 070-1111111 |
| 2 | Erik Lind | erik@example.com | 070-2222222 |

### Tabell: `film`

| film_id (PK) | filmtitel (UNIQUE) | speltid |
| :--- | :--- | :--- |
| 1 | Stjärnresan | 119 min |
| 2 | Månjakten | 99 min |

### Tabell: `uthyrning`

| uthyrningsnummer (PK) | datum | kund_id (FK) | film_id (FK) |
| :--- | :--- | :--- | :--- |
| 101 | 2026-11-01 | 1 | 1 |
| 102 | 2026-11-02 | 2 | 2 |
| 103 | 2026-11-05 | 1 | 2 |

---