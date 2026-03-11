package financeapp;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {
    // Adresa lokalnog MongoDB servera [cite: 22]
    private static final String URI = "mongodb://localhost:27017";
    // Naziv baze podataka [cite: 24]
    private static final String DB_NAME = "financeTrackerDB";
    private static MongoClient client = null;

    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(URI); // Kreiranje konekcije [cite: 29]
        }
        return client.getDatabase(DB_NAME); // Povrat baze podataka [cite: 30]
    }
}