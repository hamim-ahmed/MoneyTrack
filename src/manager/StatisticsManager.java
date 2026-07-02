package manager;

import model.Transaction;
import model.enums.TransactionType;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Statistics Manager
 *
 * Handles all financial calculations.
 * ------------------------------------------------------------
 */
public class StatisticsManager {

    private final TransactionManager transactionManager;

    public StatisticsManager() {

        transactionManager = new TransactionManager();

    }

    /**
     * Total Income
     */
    public double getTotalIncome(int userId) {

        double total = 0;

        List<Transaction> transactions =
                transactionManager.getUserTransactions(userId);

        for (Transaction transaction : transactions) {

            if (transaction.getType() == TransactionType.INCOME) {

                total += transaction.getAmount();

            }

        }

        return total;

    }


    /**
     * ------------------------------------------------------------
     * Total Income (Date Range)
     * ------------------------------------------------------------
     */
    public double getTotalIncome(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        double total = 0;

        List<Transaction> transactions =
                transactionManager.getIncomeTransactions(
                        userId,
                        fromDate,
                        toDate
                );

        for (Transaction transaction : transactions) {

            total += transaction.getAmount();

        }

        return total;

    }

    /**
     * Total Expense
     */
    public double getTotalExpense(int userId) {

        double total = 0;

        List<Transaction> transactions =
                transactionManager.getUserTransactions(userId);

        for (Transaction transaction : transactions) {

            if (transaction.getType() == TransactionType.EXPENSE) {

                total += transaction.getAmount();

            }

        }

        return total;

    }

    /**
     * ------------------------------------------------------------
     * Total Expense (Date Range)
     * ------------------------------------------------------------
     */
    public double getTotalExpense(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        double total = 0;

        List<Transaction> transactions =
                transactionManager.getExpenseTransactions(
                        userId,
                        fromDate,
                        toDate
                );

        for (Transaction transaction : transactions) {

            total += transaction.getAmount();

        }

        return total;

    }



    /**
     * Current Balance
     */
    public double getCurrentBalance(int userId) {

        return getTotalIncome(userId) - getTotalExpense(userId);

    }

    /**
     * ------------------------------------------------------------
     * Balance (Date Range)
     * ------------------------------------------------------------
     */
    public double getCurrentBalance(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        return getTotalIncome(
                userId,
                fromDate,
                toDate
        ) -
                getTotalExpense(
                        userId,
                        fromDate,
                        toDate
                );

    }

    /**
     * Saving Percentage
     */
    public double getSavingPercentage(int userId) {

        double income = getTotalIncome(userId);

        if (income == 0) {

            return 0;

        }

        return (getCurrentBalance(userId) / income) * 100;

    }


    /**
     * ------------------------------------------------------------
     * Saving Percentage (Date Range)
     * ------------------------------------------------------------
     */
    public double getSavingPercentage(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        double income =
                getTotalIncome(
                        userId,
                        fromDate,
                        toDate
                );

        if (income == 0) {

            return 0;

        }

        return (
                getCurrentBalance(
                        userId,
                        fromDate,
                        toDate
                ) / income
        ) * 100;

    }

    /**
     * Recent Transactions
     */
    public List<Transaction> getRecentTransactions(int userId, int limit) {

        List<Transaction> list =
                new ArrayList<>(
                        transactionManager.getUserTransactions(userId)
                );

        list.sort(
                Comparator.comparing(Transaction::getDate).reversed()
        );

        if (list.size() <= limit) {

            return list;

        }

        return list.subList(0, limit);

    }

    /**
     * ------------------------------------------------------------
     * Recent Transactions (Date Range)
     * ------------------------------------------------------------
     */
    public List<Transaction> getRecentTransactions(
            int userId,
            LocalDate fromDate,
            LocalDate toDate,
            int limit
    ) {

        List<Transaction> list =
                new ArrayList<>(
                        transactionManager.getUserTransactions(
                                userId,
                                fromDate,
                                toDate
                        )
                );

        list.sort(
                Comparator.comparing(
                        Transaction::getDate
                ).reversed()
        );

        if (list.size() <= limit) {

            return list;

        }

        return list.subList(
                0,
                limit
        );

    }



    /**
     * Expense by Category
     */
    public Map<String, Double> getExpenseSummary(int userId) {

        Map<String, Double> map = new HashMap<>();

        List<Transaction> transactions =
                transactionManager.getExpenseTransactions(userId);

        for (Transaction transaction : transactions) {

            String category = transaction.getCategory();

            double amount = transaction.getAmount();

            map.put(
                    category,
                    map.getOrDefault(category, 0.0) + amount
            );

        }

        return map;

    }

    /**
     * ------------------------------------------------------------
     * Expense Summary (Date Range)
     * ------------------------------------------------------------
     */
    public Map<String, Double> getExpenseSummary(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        Map<String, Double> summary = new HashMap<>();

        List<Transaction> transactions =
                transactionManager.getExpenseTransactions(
                        userId,
                        fromDate,
                        toDate
                );

        for (Transaction transaction : transactions) {

            summary.put(

                    transaction.getCategory(),

                    summary.getOrDefault(
                            transaction.getCategory(),
                            0.0
                    ) + transaction.getAmount()

            );

        }

        return summary;

    }

    /**
     * Income by Category
     */
    public Map<String, Double> getIncomeSummary(int userId) {

        Map<String, Double> map = new HashMap<>();

        List<Transaction> transactions =
                transactionManager.getIncomeTransactions(userId);

        for (Transaction transaction : transactions) {

            String category = transaction.getCategory();

            double amount = transaction.getAmount();

            map.put(
                    category,
                    map.getOrDefault(category, 0.0) + amount
            );

        }

        return map;

    }

    /**
     * ------------------------------------------------------------
     * Income Summary (Date Range)
     * ------------------------------------------------------------
     */
    public Map<String, Double> getIncomeSummary(
            int userId,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        Map<String, Double> summary = new HashMap<>();

        List<Transaction> transactions =
                transactionManager.getIncomeTransactions(
                        userId,
                        fromDate,
                        toDate
                );

        for (Transaction transaction : transactions) {

            summary.put(

                    transaction.getCategory(),

                    summary.getOrDefault(
                            transaction.getCategory(),
                            0.0
                    ) + transaction.getAmount()

            );

        }

        return summary;

    }

}