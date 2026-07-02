package ui.panel;

import manager.StatisticsManager;
import model.User;
import ui.component.DashboardCard;
import ui.component.ModernScrollPane;
import ui.component.ModernTable;
import util.AppColors;
import util.ApplicationFilter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Statistics Panel
 * ------------------------------------------------------------
 * Displays financial summaries grouped by category.
 * ------------------------------------------------------------
 */
public class StatisticsPanel extends JPanel {

    //==========================================================
    // Business Logic
    //==========================================================

    private final StatisticsManager statisticsManager;

    //==========================================================
    // Current User
    //==========================================================

    private final User currentUser;

    //==========================================================
    // Summary Cards
    //==========================================================

    private DashboardCard incomeCard;

    private DashboardCard expenseCard;

    private DashboardCard balanceCard;

    private DashboardCard savingCard;

    //==========================================================
    // Tables
    //==========================================================

    private ModernTable incomeTable;

    private ModernTable expenseTable;

    private DefaultTableModel incomeModel;

    private DefaultTableModel expenseModel;

    //==========================================================
    // Constructor
    //==========================================================

    public StatisticsPanel(User user) {

        currentUser = user;

        statisticsManager = new StatisticsManager();

        initializeUI();

        loadStatistics();

    }

    //==========================================================
    // UI
    //==========================================================

    private void initializeUI() {

        setLayout(new BorderLayout(20,20));

        setBackground(AppColors.BACKGROUND);

        setBorder(new EmptyBorder(20,20,20,20));

        add(createTopPanel(), BorderLayout.NORTH);

        add(createCenterPanel(), BorderLayout.CENTER);

    }

    //==========================================================
    // Summary Cards
    //==========================================================

    private JPanel createTopPanel() {

        JPanel panel = new JPanel(new GridLayout(1,4,20,20));

        panel.setOpaque(false);

        incomeCard = new DashboardCard(
                "Total Income",
                "৳ 0.00",
                AppColors.SUCCESS
        );

        expenseCard = new DashboardCard(
                "Total Expense",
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
    // Center Panel
    //==========================================================

    private JPanel createCenterPanel() {

        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));

        panel.setOpaque(false);

        panel.add(createIncomeSummaryPanel());

        panel.add(createExpenseSummaryPanel());

        return panel;

    }

    //==========================================================
    // Income Summary
    //==========================================================

    private JPanel createIncomeSummaryPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(Color.WHITE);

        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Income By Category");

        title.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                20
        ));

        panel.add(title, BorderLayout.NORTH);

        incomeModel = new DefaultTableModel(
                new Object[]{
                        "Category",
                        "Total Amount"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        incomeTable = new ModernTable();

        incomeTable.setModel(incomeModel);

        incomeTable.getTableHeader()
                .setReorderingAllowed(false);

        panel.add(
                new ModernScrollPane(incomeTable),
                BorderLayout.CENTER
        );

        return panel;

    }

    //==========================================================
    // Expense Summary
    //==========================================================

    private JPanel createExpenseSummaryPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(Color.WHITE);

        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Expense By Category");

        title.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                20
        ));

        panel.add(title, BorderLayout.NORTH);

        expenseModel = new DefaultTableModel(
                new Object[]{
                        "Category",
                        "Total Amount"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        expenseTable = new ModernTable();

        expenseTable.setModel(expenseModel);

        expenseTable.getTableHeader()
                .setReorderingAllowed(false);

        panel.add(
                new ModernScrollPane(expenseTable),
                BorderLayout.CENTER
        );

        return panel;

    }

    //==========================================================
    // Load Statistics
    //==========================================================

    private void loadStatistics() {

        double income;
        double expense;
        double balance;
        double saving;

        if (ApplicationFilter.hasFilter()) {

            income = statisticsManager.getTotalIncome(
                    currentUser.getId(),
                    ApplicationFilter.getFromDate(),
                    ApplicationFilter.getToDate()
            );

            expense = statisticsManager.getTotalExpense(
                    currentUser.getId(),
                    ApplicationFilter.getFromDate(),
                    ApplicationFilter.getToDate()
            );

            balance = statisticsManager.getCurrentBalance(
                    currentUser.getId(),
                    ApplicationFilter.getFromDate(),
                    ApplicationFilter.getToDate()
            );

            saving = statisticsManager.getSavingPercentage(
                    currentUser.getId(),
                    ApplicationFilter.getFromDate(),
                    ApplicationFilter.getToDate()
            );

        } else {

            income = statisticsManager.getTotalIncome(currentUser.getId());

            expense = statisticsManager.getTotalExpense(currentUser.getId());

            balance = statisticsManager.getCurrentBalance(currentUser.getId());

            saving = statisticsManager.getSavingPercentage(currentUser.getId());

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
                String.format("%.1f %%", saving)
        );

        loadIncomeSummary();

        loadExpenseSummary();

    }

    //==========================================================
    // Income Summary
    //==========================================================

    private void loadIncomeSummary() {

        incomeModel.setRowCount(0);

        Map<String, Double> summary;

        if (ApplicationFilter.hasFilter()) {

            summary =
                    statisticsManager.getIncomeSummary(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

        } else {

            summary =
                    statisticsManager.getIncomeSummary(
                            currentUser.getId()
                    );

        }

        for (Map.Entry<String, Double> entry : summary.entrySet()) {

            incomeModel.addRow(
                    new Object[]{

                            entry.getKey(),

                            String.format(
                                    "৳ %,.2f",
                                    entry.getValue()
                            )

                    }
            );

        }

    }

    //==========================================================
    // Expense Summary
    //==========================================================

    private void loadExpenseSummary() {

        expenseModel.setRowCount(0);

        Map<String, Double> summary;

        if (ApplicationFilter.hasFilter()) {

            summary =
                    statisticsManager.getExpenseSummary(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

        } else {

            summary =
                    statisticsManager.getExpenseSummary(
                            currentUser.getId()
                    );

        }

        for (Map.Entry<String, Double> entry : summary.entrySet()) {

            expenseModel.addRow(
                    new Object[]{

                            entry.getKey(),

                            String.format(
                                    "৳ %,.2f",
                                    entry.getValue()
                            )

                    }
            );

        }

    }

    //==========================================================
    // Refresh
    //==========================================================

    /**
     * Reload all statistics.
     *
     * Can be called after adding
     * income or expense.
     */
    public void refreshStatistics() {

        loadStatistics();

    }

}