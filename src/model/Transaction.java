package model;

import java.time.LocalDate;
import model.enums.TransactionType;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Represents a financial transaction.
 * ------------------------------------------------------------
 */
public class Transaction {

    private int id;
    private int userId;
    private TransactionType type;
    private LocalDate date;
    private String category;
    private double amount;
    private String description;

    public Transaction() {
    }

    public Transaction(int id, int userId, TransactionType type,
                       LocalDate date, String category,
                       double amount, String description) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return type + " | " + category + " | " + amount;
    }
}
