package ui.panel;

import manager.UserManager;
import model.User;
import model.enums.UserRole;
import ui.component.ModernScrollPane;
import ui.component.ModernTable;
import ui.component.RoundedButton;
import ui.component.RoundedTextField;
import util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Admin Panel
 * ------------------------------------------------------------
 * Administrator can:
 *  - Add Member
 *  - Delete Member
 *  - View All Members
 * ------------------------------------------------------------
 */
public class AdminPanel extends JPanel {

    //==========================================================
    // Managers
    //==========================================================

    private final UserManager userManager;

    //==========================================================
    // Form Components
    //==========================================================

    private RoundedTextField fullNameField;

    private RoundedTextField usernameField;

    private RoundedTextField passwordField;

    private JComboBox<UserRole> roleCombo;

    private RoundedButton addButton;

    private RoundedButton deleteButton;

    //==========================================================
    // Table
    //==========================================================

    private ModernTable memberTable;

    private DefaultTableModel tableModel;

    //==========================================================
    // Constructor
    //==========================================================

    public AdminPanel() {

        userManager = new UserManager();

        initializeUI();

        registerEvents();

        loadUsers();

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

        add(createFormPanel(),BorderLayout.NORTH);

        add(createTablePanel(),BorderLayout.CENTER);

    }

    //==========================================================
    // Form Panel
    //==========================================================

    private JPanel createFormPanel(){

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                AppColors.BORDER
                        ),

                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )

                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(8,8,8,8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(new JLabel("Full Name"),gbc);

        gbc.gridx++;

        panel.add(new JLabel("Username"),gbc);

        gbc.gridx++;

        panel.add(new JLabel("Password"),gbc);

        gbc.gridx++;

        panel.add(new JLabel("Role"),gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;

        fullNameField =
                new RoundedTextField(18);

        panel.add(fullNameField,gbc);

        gbc.gridx++;

        usernameField =
                new RoundedTextField(15);

        panel.add(usernameField,gbc);

        gbc.gridx++;

        passwordField =
                new RoundedTextField(15);

        panel.add(passwordField,gbc);

        gbc.gridx++;

        roleCombo =
                new JComboBox<>(UserRole.values());

        panel.add(roleCombo,gbc);

        gbc.gridx++;

        addButton =
                new RoundedButton("Add Member");

        panel.add(addButton,gbc);

        return panel;

    }



    //==========================================================
    // Table Panel
    //==========================================================

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setOpaque(false);

        JLabel titleLabel = new JLabel("Registered Members");

        titleLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                22
        ));

        panel.add(titleLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new Object[]{
                        "ID",
                        "Full Name",
                        "Username",
                        "Role"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        memberTable = new ModernTable();

        memberTable.setModel(tableModel);

        memberTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        memberTable.getTableHeader()
                .setReorderingAllowed(false);

        panel.add(
                new ModernScrollPane(memberTable),
                BorderLayout.CENTER
        );

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setOpaque(false);

        deleteButton = new RoundedButton(
                "Delete Selected"
        );

        bottomPanel.add(deleteButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;

    }

    //==========================================================
    // Load Users
    //==========================================================

    private void loadUsers() {

        tableModel.setRowCount(0);

        for (User user : userManager.getAllUsers()) {

            tableModel.addRow(
                    new Object[]{

                            user.getId(),

                            user.getFullName(),

                            user.getUsername(),

                            user.getRole()

                    }
            );

        }

    }


    //==========================================================
    // Add Member
    //==========================================================

    private void addMember() {

        String fullName = fullNameField.getText().trim();

        String username = usernameField.getText().trim();

        String password = passwordField.getText().trim();

        UserRole role =
                (UserRole) roleCombo.getSelectedItem();

        if (fullName.isEmpty()
                || username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        User user = new User();

        user.setFullName(fullName);

        user.setUsername(username);

        user.setPassword(password);

        user.setRole(role);

        boolean success =
                userManager.addUser(user);

        if (!success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;

        }

        JOptionPane.showMessageDialog(
                this,
                "Member added successfully."
        );

        clearForm();

        loadUsers();

    }

    //==========================================================
    // Delete Selected User
    //==========================================================

    private void deleteSelectedUser() {

        int row =
                memberTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user."
            );

            return;

        }

        int id = Integer.parseInt(
                tableModel.getValueAt(row,0).toString()
        );

        int option =
                JOptionPane.showConfirmDialog(

                        this,

                        "Delete selected member?",

                        "Confirm",

                        JOptionPane.YES_NO_OPTION

                );

        if(option != JOptionPane.YES_OPTION){

            return;

        }

        if(userManager.deleteUser(id)){

            loadUsers();

        }

    }

    //==========================================================
    // Clear Form
    //==========================================================

    private void clearForm(){

        fullNameField.setText("");

        usernameField.setText("");

        passwordField.setText("");

        roleCombo.setSelectedIndex(0);

        fullNameField.requestFocus();

    }

    //==========================================================
    // Register Events
    //==========================================================

    private void registerEvents(){

        addButton.addActionListener(
                e -> addMember()
        );

        deleteButton.addActionListener(
                e -> deleteSelectedUser()
        );

    }

}