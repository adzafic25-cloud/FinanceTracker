package financeapp;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;

public class TransactionManager {
    private final MongoCollection<Document> collection;

    public TransactionManager() {
        MongoDatabase db = MongoDBConnection.getDatabase(); [cite: 78]
        this.collection = db.getCollection("transactions"); [cite: 78]
    }

    // Spremanje transakcije u bazu [cite: 80, 117]
    public void addTransaction(Transaction t) {
        collection.insertOne(t.toDocument()); [cite: 82]
    }

    // Dohvaćanje svih transakcija iz baze [cite: 83, 117]
    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator(); [cite: 84]

        while (cursor.hasNext()) {
            Document d = cursor.next(); [cite: 86]
            list.add(new Transaction(
                    d.getString("type"),
                    d.getDouble("amount"),
                    d.getString("description")
            )); [cite: 87, 93, 94]
        }
        return list;
    }

    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Prihod")) { [cite: 99]
                total += t.getAmount(); [cite: 100]
            }
        }
        return total;
    }

    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Rashod")) { [cite: 108]
                total += t.getAmount(); [cite: 109]
            }
        }
        return total;
    }
}