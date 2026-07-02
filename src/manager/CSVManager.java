package manager;

import model.Category;
import model.Transaction;
import model.User;
import model.enums.TransactionType;
import model.enums.UserRole;
import util.Constants;
import util.CSVUtil;
import util.DateUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Class : CSVManager
 *
 * Description:
 * Handles all CSV read/write operations. Other manager classes
 * should never read CSV files directly.
 * ------------------------------------------------------------
 */
public class CSVManager {

    /* -------------------- USERS -------------------- */

    public List<User> loadUsers() {
        List<User> users = new ArrayList<>();

        try {
            List<String> lines = CSVUtil.readAllLines(Constants.USER_FILE);

            for (String line : lines) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",", -1);
                if (p.length < 5) continue;

                users.add(new User(
                        Integer.parseInt(p[0]),
                        p[1],
                        p[2],
                        p[3],
                        UserRole.valueOf(p[4])
                ));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return users;
    }

    public void saveUsers(List<User> users) {
        List<String> lines = new ArrayList<>();

        for (User u : users) {
            lines.add(String.format("%d,%s,%s,%s,%s",
                    u.getId(),
                    u.getFullName(),
                    u.getUsername(),
                    u.getPassword(),
                    u.getRole().name()));
        }

        try {
            CSVUtil.writeAllLines(Constants.USER_FILE, lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* ---------------- TRANSACTIONS ---------------- */

    public List<Transaction> loadTransactions() {

        List<Transaction> transactions = new ArrayList<>();

        try {
            List<String> lines = CSVUtil.readAllLines(Constants.TRANSACTION_FILE);

            for (String line : lines) {

                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",", -1);

                if (p.length < 7) continue;

                transactions.add(new Transaction(
                        Integer.parseInt(p[0]),
                        Integer.parseInt(p[1]),
                        TransactionType.valueOf(p[2]),
                        DateUtil.parse(p[3]),
                        p[4],
                        Double.parseDouble(p[5]),
                        p[6]
                ));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return transactions;
    }

    public void saveTransactions(List<Transaction> transactions) {

        List<String> lines = new ArrayList<>();

        for (Transaction t : transactions) {

            lines.add(String.format("%d,%d,%s,%s,%s,%.2f,%s",
                    t.getId(),
                    t.getUserId(),
                    t.getType().name(),
                    DateUtil.format(t.getDate()),
                    t.getCategory(),
                    t.getAmount(),
                    t.getDescription()));
        }

        try {
            CSVUtil.writeAllLines(Constants.TRANSACTION_FILE, lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* ---------------- CATEGORIES ---------------- */

    public List<Category> loadCategories() {

        List<Category> categories = new ArrayList<>();

        try {

            List<String> lines = CSVUtil.readAllLines(Constants.CATEGORY_FILE);

            for (String line : lines) {

                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",", -1);

                if (p.length < 2) continue;

                categories.add(new Category(p[0], p[1]));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return categories;
    }

    public void saveCategories(List<Category> categories) {

        List<String> lines = new ArrayList<>();

        for (Category c : categories) {
            lines.add(c.getType() + "," + c.getName());
        }

        try {
            CSVUtil.writeAllLines(Constants.CATEGORY_FILE, lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
