# Personalregister – Laboration 1

Databas- och Java-applikation för hantering av anställda, avdelningar och passerkort.

## 1. Datamodell och motiveringar

Databasen personalregister är uppdelad i tre tabeller för att undvika dubbel lagring och säkerställa dataintegritet:

* **`avdelning`** – Lagrar unika avdelningsnamn (`UNIQUE`) så att samma avdelning inte registreras flera gånger.
* **`anstalld`** – Lagrar anställdas uppgifter och kopplas till en avdelning via `avdelning_id` (`NOT NULL` + `FOREIGN KEY`). Detta skapar en **1:N-relation** (en avdelning kan ha många anställda, en anställd måste tillhöra exakt en avdelning).
* **`passerkort`** – Lagrar kortnummer (`UNIQUE`) och utfärdandedatum. Kopplas till `anstalld` via `anstalld_id` som har både `FOREIGN KEY` och `UNIQUE`. Detta skapar en **1:1-relation** där en anställd högst kan ha ett passerkort, men inte behöver ha något.

### ER-diagram

![ER-diagram över personalregister](diagram.png)

---

## 2. SQL-frågor och resultat

### INNER JOIN – Anställda och deras avdelning
Hämtar samtliga anställda tillsammans med namnet på den avdelning de tillhör. Avdelningar utan anställda (t.ex. Marknad) visas inte eftersom `INNER JOIN` kräver matchning i båda tabellerna.

![Resultat av INNER JOIN](C:\Users\dario\Pictures\inner_join.png)

### LEFT JOIN – Alla avdelningar och eventuella anställda
Utgår från `avdelning` och hämtar tillhörande anställda. Eftersom `LEFT JOIN` används finns alla avdelningar kvar i resultatet – även **Marknad**, som saknar anställda och därför får `<null>` i kolumnerna för för- och efternamn.

![Resultat av LEFT JOIN](C:\Users\dario\Pictures\left_join.png)

---

## 3. Java-applikationen

### Hur klasserna motsvarar datamodellen
Varje tabell i databasen motsvaras av en modellklass i paketet `se.iths.dario.employeeregister.model`:
* `Avdelning` motsvarar tabellen `avdelning`.
* `Passerkort` motsvarar tabellen `passerkort`.
* `Anstalld` motsvarar tabellen `anstalld`.

### Representation av relationer i Java
I stället för att lagra främmande nycklar som heltal (`int`), använder Java-klasserna direkta objektreferenser med enkelriktade kopplingar från `Anstalld`:
* **1:N (`Anstalld` $\rightarrow$ `Avdelning`):** `Anstalld` har ett obligatoriskt fält `private Avdelning avdelning;` som valideras i konstruktorn så att det inte kan vara `null`.
* **1:1 (`Anstalld` $\rightarrow$ `Passerkort`):** `Anstalld` har ett valfritt fält `private Passerkort passerkort;` som tilldelas via `setPasserkort(...)` och kan vara `null` om den anställde saknar kort.

### Utskrift från programmet

![Utskrift från Java-programmet](C:\Users\dario\Pictures\java_output.png)

---

## 4. Så startar du Java-programmet

1. Öppna projektet i IntelliJ IDEA (eller annan Java-IDE).
2. Navigera till `src/main/java/se/iths/dario/employeeregister/Main.java`.
3. Kör `main`-metoden i klassen `Main`.