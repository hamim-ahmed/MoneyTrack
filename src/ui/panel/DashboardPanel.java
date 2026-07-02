package ui.panel;

import manager.StatisticsManager;
import model.Transaction;
import model.User;
import ui.component.DashboardCard;
import ui.component.ModernScrollPane;
import ui.component.ModernTable;
import util.AppColors;
import util.AppFonts;
import util.ApplicationFilter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Dashboard Panel
 * ------------------------------------------------------------
 * Displays overall financial summary and
 * recent transactions.
 * ------------------------------------------------------------
 */
public class DashboardPanel extends JPanel {

    //==========================================================
    // Managers
    //==========================================================

    private final StatisticsManager statisticsManager;

    //==========================================================
    // Current User
    //==========================================================

    private final User currentUser;

    //==========================================================
    // Dashboard Cards
    //==========================================================

    private DashboardCard incomeCard;

    private DashboardCard expenseCard;

    private DashboardCard balanceCard;

    private DashboardCard savingCard;

    //==========================================================
    // Recent Transaction Table
    //==========================================================

    private ModernTable recentTable;

    private DefaultTableModel tableModel;

    //==========================================================
    // Constructor
    //==========================================================

    public DashboardPanel(User user) {

        currentUser = user;

        statisticsManager = new StatisticsManager();

        initializeUI();

        loadDashboard();

    }

    //==========================================================
    // UI
    //==========================================================

    private void initializeUI() {

        setLayout(new BorderLayout(20,20));

        setBackground(AppColors.BACKGROUND);

        setBorder(new EmptyBorder(
                20,
                20,
                20,
                20
        ));

        add(createSummaryPanel(), BorderLayout.NORTH);

        add(createRecentPanel(), BorderLayout.CENTER);

    }

    //==========================================================
    // Summary Cards
    //==========================================================

    private JPanel createSummaryPanel() {

        JPanel panel = new JPanel(
                new GridLayout(1,4,20,20)
        );

        panel.setOpaque(false);

        incomeCard = new DashboardCard(
                "Income",
                "৳ 0.00",
                AppColors.SUCCESS
        );

        expenseCard = new DashboardCard(
                "Expense",
                "৳ 0.00",
                AppColors.DANGER
        );

        balanceCard = new DashboardCard(
                "Balance",
                "৳ 0.00",
                AppColors.PRIMARY
        );

        savingCard = new DashboardCard(
                "Savings",
                "0 %",
                AppColors.WARNING
        );

        panel.add(incomeCard);

        panel.add(expenseCard);

        panel.add(balanceCard);

        panel.add(savingCard);

        return panel;

    }


    //==========================================================
    // Recent Transactions Panel
    //==========================================================

    private JPanel createRecentPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(false);

        JLabel titleLabel = new JLabel("Recent Transactions");

        titleLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                22
        ));

        titleLabel.setForeground(AppColors.TEXT_PRIMARY);

        panel.add(titleLabel, BorderLayout.NORTH);

        String[] columns = {
                "Date",
                "Category",
                "Type",
                "Amount",
                "Description"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        recentTable = new ModernTable();

        recentTable.setModel(tableModel);

        recentTable.getTableHeader().setReorderingAllowed(false);

        recentTable.setRowSelectionAllowed(true);

        recentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        ModernScrollPane scrollPane =
                new ModernScrollPane(recentTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;

    }

    //==========================================================
    // Load Dashboard
    //==========================================================

    private void loadDashboard() {

        double income;

        double expense;

        double balance;

        double saving;

        if (ApplicationFilter.hasFilter()) {

            income =
                    statisticsManager.getTotalIncome(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

            expense =
                    statisticsManager.getTotalExpense(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

            balance =
                    statisticsManager.getCurrentBalance(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

            saving =
                    statisticsManager.getSavingPercentage(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

        }
        else {

            income =
                    statisticsManager.getTotalIncome(
                            currentUser.getId()
                    );

            expense =
                    statisticsManager.getTotalExpense(
                            currentUser.getId()
                    );

            balance =
                    statisticsManager.getCurrentBalance(
                            currentUser.getId()
                    );

            saving =
                    statisticsManager.getSavingPercentage(
                            currentUser.getId()
                    );

        }

        incomeCard.setValue(
                String.format("৳ %,.2f", income)
        );

        expenseCard.setValue(
                String.format("৳ %,.2f", expense)
        );

        balanceCard.setValue(
                String.format("৳ %,.2f", balance)
        );

        savingCard.setValue(
                String.format(
                        "৳ %,.2f (%.1f%%)",
                        balance,
                        saving
                )
        );

        loadRecentTransactions();

    }


    //==========================================================
    // Load Recent Transactions
    //==========================================================

    private void loadRecentTransactions() {

        tableModel.setRowCount(0);

        List<Transaction> transactions;

        if (ApplicationFilter.hasFilter()) {

            transactions =
                    statisticsManager.getRecentTransactions(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate(),
                            10
                    );

        }
        else {

            transactions =
                    statisticsManager.getRecentTransactions(
                            currentUser.getId(),
                            10
                    );

        }

        for (Transaction transaction : transactions) {

            tableModel.addRow(

                    new Object[]{

                            transaction.getDate(),

                            transaction.getCategory(),

                            transaction.getType(),

                            String.format(
                                    "৳ %,.2f",
                                    transaction.getAmount()
                            ),

                            transaction.getDescription()

                    }

            );

        }

    }

    //==========================================================
    // Refresh Dashboard
    //==========================================================

    /**
     * Reloads all dashboard statistics.
     *
     * This method should be called after
     * adding or deleting a transaction.
     */
    public void refreshDashboard() {

        loadDashboard();

    }

}