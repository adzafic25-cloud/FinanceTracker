FinanceTracker - Sistem za praćenje ličnih finansija
FinanceTracker je desktop aplikacija razvijena kao dio praktičnog rada iz predmeta Programiranje u Javi. Aplikacija omogućava korisnicima digitalno vođenje evidencije o prihodima i rashodima, koristeći modernu NoSQL (MongoDB) bazu podataka za sigurnu pohranu informacija.

PREGLED INTERFEJSA
Korisnički interfejs je dizajniran pomoću IntelliJ GUI Designer-a i optimizovan za brz unos podataka:

-Sekcija za Prihode: Namjenska polja za unos iznosa i odabir izvora (Plata, Stipendija, Poklon, itd.).

-Sekcija za Rashode: Polja za unos troškova sa kategorizacijom (Računi, Hrana, itd.).

-Tabelarni prikaz: JTable komponenta koja u realnom vremenu prikazuje sve zapise iz baze.

-Statusna traka: Dinamički obračun ukupnog prihoda, rashoda i salda sa vizuelnom indikacijom (boja se mijenja u zavisnosti od stanja balansa).

TEHNIČKA ARHITEKTURA
Projekat prati modularni pristup kako bi se osigurala preglednost koda:

-Model (Transaction.java): Definiše strukturu podataka i omogućava konverziju Java objekata u BSON dokumente za MongoDB.

-Upravljanje podacima (TransactionManager.java): Implementira puni CRUD ciklus:

-addTransaction: Upis novih podataka.

-getAllTransactions: Dohvatanje podataka uz validaciju numeričkih tipova.

-updateTransactionByValues: Ažuriranje postojećih zapisa.

-deleteTransactionByValues: Brisanje specifičnih redova.

-Konekcija (MongoDBConnection.java): Koristi Singleton dizajn obrazac za upravljanje vezom sa bazom, čime se optimizuje potrošnja resursa.

-GUI Logika (FinanceTrackerForm.java): Upravlja događajima (Event Handling) i povezuje vizuelne komponente sa logikom menadžera.

-Main (Main.java): Postavlja nativni izgled operativnog sistema (System Look & Feel) i inicijalizuje aplikaciju kroz SwingUtilities.

KLJUČNE FUNKCIONALNOSTI
1.Automatsko prepoznavanje tipa: Sistem na osnovu ključnih riječi (npr. "plata") automatski prepoznaje da li je stavka prihod ili rashod.

2.Interaktivno ažuriranje: Klikom na red u tabeli, podaci se automatski vraćaju u polja za unos radi lakše izmjene.

3.Sigurnost podataka: Svi podaci se trajno čuvaju u lokalnoj MongoDB bazi pod nazivom financeTrackerDB.

4.Bulk Delete: Opcija za brzo čišćenje kompletne baze podataka.

UPUSTVO ZA POKRETANJE
Da biste pokrenuli projekat u razvojnom okruženju, pratite ove korake:

-Instalacija MongoDB-a: Osigurajte da je MongoDB server aktivan na localhost:27017.

-Konfiguracija biblioteka: U Project Structure dodajte MongoDB Java Driver (mongodb-driver-sync, mongodb-driver-core, bson).

-Pokretanje: Pokrenite Main.java klasu.

KORIŠTENJE:

1.Unesite iznos i odaberite kategoriju.

2.Kliknite na Add (Izračunaj) za spremanje.

3.Za brisanje, selektujte red u tabeli i kliknite Obriši red.



Amar Džafić 
Programiranje u Javi
Informatika i računarstvo, III godina.
IPI Akademija Tuzla
2026.god.

