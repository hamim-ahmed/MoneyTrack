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
 * Users Panel
 * ------------------------------------------------------------
 * Administrator User Management
 * ------------------------------------------------------------
 */
public class UsersPanel extends JPanel {

    //==========================================================
    // Managers
    //==========================================================

    private final UserManager userManager;

    private final User currentUser;

    //==========================================================
    // Form Components
    //==========================================================

    private RoundedTextField fullNameField;

    private RoundedTextField usernameField;

    private RoundedTextField passwordField;

    private JComboBox<UserRole> roleCombo;

    private RoundedButton addButton;

    private RoundedButton updateButton;

    private RoundedButton clearButton;

    private RoundedButton deleteButton;

    //==========================================================
    // Table
    //==========================================================

    private ModernTable userTable;

    private DefaultTableModel tableModel;

    private User selectedUser;

    //==========================================================
    // Constructor
    //==========================================================

    public UsersPanel(User currentUser) {

        this.currentUser = currentUser;

        this.userManager = new UserManager();

        initializeUI();

        registerEvents();

        loadUsers();

    }

    //==========================================================
    // UI
    //==========================================================

    private void initializeUI() {

        setLayout(new BorderLayout(20, 20));

        setBackground(AppColors.BACKGROUND);

        setBorder(new EmptyBorder(
                20,
                20,
                20,
                20
        ));

        JPanel centerPanel = new JPanel(
                new BorderLayout(20,20)
        );

        centerPanel.setOpaque(false);

        JLabel titleLabel =
                new JLabel("User Management");

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        26
                )
        );

        centerPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        JPanel contentPanel =
                new JPanel(
                        new BorderLayout(20,20)
                );

        contentPanel.setOpaque(false);

        contentPanel.add(
                createTopPanel(),
                BorderLayout.NORTH
        );

        contentPanel.add(
                createTablePanel(),
                BorderLayout.CENTER
        );

        centerPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        add(centerPanel);

    }

    //==========================================================
    // Top Panel
    //==========================================================

    private JPanel createTopPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(AppColors.BORDER),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(new JLabel("Full Name"), gbc);

        gbc.gridx++;

        panel.add(new JLabel("Username"), gbc);

        gbc.gridx++;

        panel.add(new JLabel("Password"), gbc);

        gbc.gridx++;

        panel.add(new JLabel("Role"), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;

        fullNameField = new RoundedTextField(18);

        panel.add(fullNameField, gbc);

        gbc.gridx++;

        usernameField = new RoundedTextField(15);

        panel.add(usernameField, gbc);

        gbc.gridx++;

        passwordField = new RoundedTextField(15);

        panel.add(passwordField, gbc);

        gbc.gridx++;

        roleCombo = new JComboBox<>(UserRole.values());

        panel.add(roleCombo, gbc);

        gbc.gridx++;

        addButton = new RoundedButton("Add");

        panel.add(addButton, gbc);

        gbc.gridx++;

        updateButton = new RoundedButton("Update");

        panel.add(updateButton, gbc);

        gbc.gridx++;

        clearButton = new RoundedButton("Clear");

        panel.add(clearButton, gbc);

        return panel;

    }


    //==========================================================
    // User Table
    //==========================================================

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setOpaque(false);

        JLabel titleLabel = new JLabel("Registered Users");

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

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

        userTable = new ModernTable();

        userTable.setModel(tableModel);

        userTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        panel.add(
                new ModernScrollPane(userTable),
                BorderLayout.CENTER
        );

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setOpaque(false);

        deleteButton =
                new RoundedButton("Delete Selected");

        deleteButton.setButtonColor(
                AppColors.DANGER
        );

        bottomPanel.add(deleteButton);

        panel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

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
    // Fill Form From Selected Row
    //==========================================================

    private void loadSelectedUser() {

        int row =
                userTable.getSelectedRow();

        if (row == -1) {

            return;

        }

        int id = Integer.parseInt(
                tableModel.getValueAt(
                        row,
                        0
                ).toString()
        );

        for (User user : userManager.getAllUsers()) {

            if (user.getId() == id) {

                selectedUser = user;

                fullNameField.setText(
                        user.getFullName()
                );

                usernameField.setText(
                        user.getUsername()
                );

                passwordField.setText(
                        user.getPassword()
                );

                roleCombo.setSelectedItem(
                        user.getRole()
                );

                break;

            }

        }

    }

    //==========================================================
    // Register Events
    //==========================================================

    private void registerEvents() {

        userTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        loadSelectedUser();

                    }

                });

        clearButton.addActionListener(
                e -> clearForm()
        );

        addButton.addActionListener(
                e -> addUser()
        );

        updateButton.addActionListener(
                e -> updateUser()
        );

        deleteButton.addActionListener(
                e -> deleteUser()
        );

    }


    //==========================================================
    // Add User
    //==========================================================

    private void addUser() {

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
                    "Please fill all fields."
            );

            return;

        }

        if (userManager.findByUsername(username) != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists."
            );

            return;

        }

        User user = new User();

        user.setFullName(fullName);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);

        userManager.addUser(user);

        loadUsers();

        clearForm();

        JOptionPane.showMessageDialog(
                this,
                "User added successfully."
        );

    }

    //==========================================================
    // Update User
    //==========================================================

    private void updateUser() {

        if (selectedUser == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user."
            );

            return;

        }

        selectedUser.setFullName(
                fullNameField.getText().trim()
        );


        User existingUser =
                userManager.findByUsername(
                        usernameField.getText().trim()
                );

        if (existingUser != null
                &&
                existingUser.getId() != selectedUser.getId()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists."
            );

            return;

        }

        selectedUser.setUsername(
                usernameField.getText().trim()
        );

        selectedUser.setPassword(
                passwordField.getText().trim()
        );

        selectedUser.setRole(
                (UserRole) roleCombo.getSelectedItem()
        );

        userManager.updateUser(selectedUser);

        loadUsers();

        clearForm();

        JOptionPane.showMessageDialog(
                this,
                "User updated successfully."
        );

    }

    //==========================================================
    // Delete User
    //==========================================================

    private void deleteUser() {

        if (selectedUser == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user."
            );

            return;

        }

        if (selectedUser.getId() == currentUser.getId()) {

            JOptionPane.showMessageDialog(
                    this,
                    "You cannot delete your own account."
            );

            return;

        }

        int option = JOptionPane.showConfirmDialog(

                this,

                "Delete selected user?",

                "Confirm Delete",

                JOptionPane.YES_NO_OPTION

        );

        if (option != JOptionPane.YES_OPTION) {

            return;

        }

        userManager.deleteUser(
                selectedUser.getId()
        );

        loadUsers();

        clearForm();

        JOptionPane.showMessageDialog(
                this,
                "User deleted successfully."
        );

    }

    //==========================================================
    // Clear Form
    //==========================================================

    private void clearForm() {

        selectedUser = null;

        fullNameField.setText("");

        usernameField.setText("");

        passwordField.setText("");

        roleCombo.setSelectedIndex(0);

        userTable.clearSelection();

    }

    //==========================================================
    // Public Refresh
    //==========================================================

    public void refreshTable() {

        loadUsers();
        clearForm();

    }


}