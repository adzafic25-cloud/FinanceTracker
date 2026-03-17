package financeapp;

import org.bson.Document;

public class Transaction {
    private String type; 
    private double amount;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.type = type; [cite: 49]
        this.amount = amount; [cite: 50]
        this.description = description; [cite: 51]
    }


    public Document toDocument() {
        return new Document("type", type)
                .append("amount", amount)
                .append("description", description); [cite: 53, 56, 57]
    }

    public String getType() { return type; } [cite: 58]
    public double getAmount() { return amount; } [cite: 59]
    public String getDescription() { return description; } [cite: 60]
}
