package manager;

import model.Transaction;
import model.enums.TransactionType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Class : TransactionManager
 *
 * Handles all transaction related business logic.
 * ------------------------------------------------------------
 */
public class TransactionManager {

    private final CSVManager csvManager;

    public TransactionManager() {
        csvManager = new CSVManager();
    }

    /**
     * Returns all transactions.
     */
    public List<Transaction> getAllTransactions() {
        return csvManager.loadTransactions();
    }

    /**
     * Saves all transactions.
     */
    private void saveAllTransactions(List<Transaction> transactions) {
        csvManager.saveTransactions(transactions);
    }

    /**
     * Adds a new transaction.
     */
    public void addTransaction(Transaction transaction) {

        List<Transaction> transactions = getAllTransactions();

        transaction.setId(getNextTransactionId(transactions));

        transactions.add(transaction);

        saveAllTransactions(transactions);
    }

    /**
     * Updates an existing transaction.
     */
    public boolean updateTransaction(Transaction updatedTransaction) {

        List<Transaction> transactions = getAllTransactions();

        for (int i = 0; i < transactions.size(); i++) {

            if (transactions.get(i).getId() == updatedTransaction.getId()) {

                transactions.set(i, updatedTransaction);
                saveAllTransactions(transactions);

                return true;
            }
        }

        return false;
    }

    /**
     * Deletes a transaction.
     */
    public boolean deleteTransaction(int transactionId) {

        List<Transaction> transactions = getAllTransactions();

        boolean removed = transactions.removeIf(
                transaction -> transaction.getId() == transactionId
        );

        if (removed) {
            saveAllTransactions(transactions);
        }

        return removed;
    }

    /**
     * Returns transactions of a specific user.
     */
    public List<Transaction> getUserTransactions(int userId) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getAllTransactions()) {

            if (transaction.getUserId() == userId) {
                result.add(transaction);
            }
        }

        return result;
    }

    /**
     * ------------------------------------------------------------
     * Returns transactions of a user within a date range.
     * ------------------------------------------------------------
     */
    public List<Transaction> getUserTransactions(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getAllTransactions()) {

            if (transaction.getUserId() != userId) {
                continue;
            }

            LocalDate transactionDate =
                    transaction.getDate();

            if ((transactionDate.isEqual(fromDate)
                    || transactionDate.isAfter(fromDate))
                    &&
                    (transactionDate.isEqual(toDate)
                            || transactionDate.isBefore(toDate))) {

                result.add(transaction);

            }

        }

        return result;

    }



    /**
     * Returns only income transactions.
     */
    public List<Transaction> getIncomeTransactions(int userId) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getUserTransactions(userId)) {

            if (transaction.getType() == TransactionType.INCOME) {
                result.add(transaction);
            }
        }

        return result;
    }

    /**
     * ------------------------------------------------------------
     * Returns income transactions within a date range.
     * ------------------------------------------------------------
     */
    public List<Transaction> getIncomeTransactions(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction :
                getUserTransactions(userId, fromDate, toDate)) {

            if (transaction.getType() ==
                    TransactionType.INCOME) {

                result.add(transaction);

            }

        }

        return result;

    }

    /**
     * Returns only expense transactions.
     */
    public List<Transaction> getExpenseTransactions(int userId) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getUserTransactions(userId)) {

            if (transaction.getType() == TransactionType.EXPENSE) {
                result.add(transaction);
            }
        }

        return result;
    }

    /**
     * ------------------------------------------------------------
     * Returns expense transactions within a date range.
     * ------------------------------------------------------------
     */
    public List<Transaction> getExpenseTransactions(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction :
                getUserTransactions(userId, fromDate, toDate)) {

            if (transaction.getType() ==
                    TransactionType.EXPENSE) {

                result.add(transaction);

            }

        }

        return result;

    }

    /**
     * Returns transactions for a specific month.
     */
    public List<Transaction> getTransactionsByMonth(
            int userId,
            int year,
            int month
    ) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getUserTransactions(userId)) {

            LocalDate date = transaction.getDate();

            if (date.getYear() == year &&
                    date.getMonthValue() == month) {

                result.add(transaction);
            }
        }

        return result;
    }

    /**
     * Returns transactions by category.
     */
    public List<Transaction> getTransactionsByCategory(
            int userId,
            String category
    ) {

        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : getUserTransactions(userId)) {

            if (transaction.getCategory().equalsIgnoreCase(category)) {
                result.add(transaction);
            }
        }

        return result;
    }

    /**
     * Generates next transaction ID.
     */
    private int getNextTransactionId(List<Transaction> transactions) {

        int maxId = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getId() > maxId) {
                maxId = transaction.getId();
            }
        }

        return maxId + 1;
    }
}
