package ui.panel;

import manager.TransactionManager;
import model.Transaction;
import model.User;
import model.enums.TransactionType;
import ui.component.ModernScrollPane;
import ui.component.ModernTable;
import ui.component.RoundedButton;
import ui.component.RoundedTextField;
import util.AppColors;
import util.DateUtil;
import util.ApplicationFilter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Expense Panel
 * ------------------------------------------------------------
 */
public class ExpensePanel extends JPanel {

    private final User currentUser;
    private final TransactionManager transactionManager;

    private JComboBox<String> categoryCombo;

    private RoundedTextField amountField;
    private RoundedTextField descriptionField;

    private RoundedButton saveButton;

    private ModernTable table;
    private DefaultTableModel tableModel;

    public ExpensePanel(User user) {

        currentUser = user;

        transactionManager = new TransactionManager();

        initializeUI();

        loadExpenseTable();

    }

    private void initializeUI() {

        setLayout(new BorderLayout(20,20));

        setBackground(AppColors.BACKGROUND);

        setBorder(new EmptyBorder(20,20,20,20));

        add(createFormPanel(), BorderLayout.NORTH);

        add(createTablePanel(), BorderLayout.CENTER);

    }

    private JPanel createFormPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(AppColors.BORDER),
                        new EmptyBorder(20,20,20,20)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8,8,8,8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(new JLabel("Category"), gbc);

        gbc.gridx++;

        panel.add(new JLabel("Amount"), gbc);

        gbc.gridx++;

        panel.add(new JLabel("Description"), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;

        categoryCombo = new JComboBox<>();

        categoryCombo.addItem("Food");
        categoryCombo.addItem("Transport");
        categoryCombo.addItem("Shopping");
        categoryCombo.addItem("Medical");
        categoryCombo.addItem("Bills");
        categoryCombo.addItem("Entertainment");
        categoryCombo.addItem("Education");
        categoryCombo.addItem("Others");

        panel.add(categoryCombo, gbc);

        gbc.gridx++;

        amountField = new RoundedTextField(12);

        panel.add(amountField, gbc);

        gbc.gridx++;

        descriptionField = new RoundedTextField(20);

        panel.add(descriptionField, gbc);

        gbc.gridx++;

        saveButton = new RoundedButton("Add Expense");

        saveButton.setButtonColor(AppColors.DANGER);

        panel.add(saveButton, gbc);

        saveButton.addActionListener(e -> saveExpense());

        return panel;

    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setOpaque(false);

        tableModel = new DefaultTableModel(
                new Object[]{
                        "Date",
                        "Category",
                        "Amount",
                        "Description"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        table = new ModernTable();

        table.setModel(tableModel);

        panel.add(
                new ModernScrollPane(table),
                BorderLayout.CENTER
        );

        return panel;

    }

    private void saveExpense() {

        try {

            double amount =
                    Double.parseDouble(amountField.getText());

            Transaction transaction = new Transaction();

            transaction.setUserId(currentUser.getId());

            transaction.setType(TransactionType.EXPENSE);

            transaction.setDate(LocalDate.now());

            transaction.setCategory(
                    categoryCombo.getSelectedItem().toString()
            );

            transaction.setAmount(amount);

            transaction.setDescription(
                    descriptionField.getText()
            );

            transactionManager.addTransaction(transaction);

            amountField.setText("");

            descriptionField.setText("");

            categoryCombo.setSelectedIndex(0);

            amountField.requestFocus();

            loadExpenseTable();

        }
        catch (Exception ex){

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount."
            );

        }

    }

    private void loadExpenseTable() {

        tableModel.setRowCount(0);

        List<Transaction> transactions;

        if (ApplicationFilter.hasFilter()) {

            transactions =
                    transactionManager.getExpenseTransactions(
                            currentUser.getId(),
                            ApplicationFilter.getFromDate(),
                            ApplicationFilter.getToDate()
                    );

        } else {

            transactions =
                    transactionManager.getExpenseTransactions(
                            currentUser.getId()
                    );

        }

        for (Transaction transaction : transactions) {

            tableModel.addRow(

                    new Object[]{

                            DateUtil.format(
                                    transaction.getDate()
                            ),

                            transaction.getCategory(),

                            transaction.getAmount(),

                            transaction.getDescription()

                    }

            );

        }

    }

    //==========================================================
    // Public Refresh
    //==========================================================

    public void refreshTable() {

        loadExpenseTable();

    }

}