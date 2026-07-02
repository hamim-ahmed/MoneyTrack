package ui.panel;

import manager.UserManager;
import model.User;
import ui.component.RoundedButton;
import ui.component.RoundedPasswordField;
import ui.component.RoundedTextField;
import util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Profile Panel
 * ------------------------------------------------------------
 * Allows the current user to update
 * profile information.
 * ------------------------------------------------------------
 */
public class ProfilePanel extends JPanel {

    private final User currentUser;

    private final UserManager userManager;

    private RoundedTextField fullNameField;

    private RoundedTextField usernameField;

    private RoundedPasswordField passwordField;

    private JTextField roleField;

    private RoundedButton saveButton;

    public ProfilePanel(User user) {

        currentUser = user;

        userManager = new UserManager();

        initializeUI();

        loadUserInformation();

    }

    private void initializeUI() {

        setLayout(new BorderLayout());

        setBackground(AppColors.BACKGROUND);

        setBorder(new EmptyBorder(30,30,30,30));

        add(createFormPanel(), BorderLayout.NORTH);

    }

    private JPanel createFormPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(AppColors.BORDER),
                        new EmptyBorder(25,25,25,25)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10,10,10,10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(new JLabel("Full Name"), gbc);

        gbc.gridx = 1;

        fullNameField = new RoundedTextField(25);

        panel.add(fullNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Username"), gbc);

        gbc.gridx = 1;

        usernameField = new RoundedTextField(25);

        usernameField.setEditable(false);

        panel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1;

        passwordField = new RoundedPasswordField(25);

        panel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Role"), gbc);

        gbc.gridx = 1;

        roleField = new JTextField(25);

        roleField.setEditable(false);

        roleField.setBackground(new Color(245,245,245));

        panel.add(roleField, gbc);

        gbc.gridy++;

        gbc.gridx = 1;

        saveButton = new RoundedButton("Update Profile");

        panel.add(saveButton, gbc);

        saveButton.addActionListener(e -> updateProfile());

        return panel;

    }


    //==========================================================
    // Load User Information
    //==========================================================

    private void loadUserInformation() {

        fullNameField.setText(
                currentUser.getFullName()
        );

        usernameField.setText(
                currentUser.getUsername()
        );

        passwordField.setText(
                currentUser.getPassword()
        );

        roleField.setText(
                currentUser.getRole().toString()
        );

    }

    //==========================================================
    // Public Refresh
    //==========================================================

    public void refreshProfile() {

        loadUserInformation();

    }

    //==========================================================
    // Update Profile
    //==========================================================

    private void updateProfile() {

        String fullName =
                fullNameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                ).trim();

        if (fullName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Full name cannot be empty.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password cannot be empty.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        currentUser.setFullName(fullName);

        currentUser.setPassword(password);

        boolean success =
                userManager.updateUser(currentUser);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Profile updated successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update profile.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    }

}