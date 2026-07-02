package ui.frame;

import manager.LoginManager;
import model.User;
import ui.component.RoundedButton;
import ui.component.RoundedPasswordField;
import ui.component.RoundedTextField;
import util.AppColors;
import util.AppFonts;
import util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Login Window
 *
 * This is the first screen of the application.
 * Users enter their credentials here.
 * ------------------------------------------------------------
 */
public class LoginFrame extends JFrame {

    //============================================================
    // Business Logic
    //============================================================

    private final LoginManager loginManager;

    //============================================================
    // Components
    //============================================================

    private JPanel mainPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;

    private JLabel titleLabel;
    private JLabel subTitleLabel;

    private JLabel welcomeLabel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    private RoundedTextField usernameField;
    private RoundedPasswordField passwordField;

    private RoundedButton loginButton;

    //============================================================
    // Constructor
    //============================================================

    public LoginFrame() {

        loginManager = new LoginManager();

        initializeFrame();

        initializeComponents();

        buildUI();

        registerEvents();

    }

    //============================================================
    // Frame Settings
    //============================================================

    private void initializeFrame() {

        setTitle(Constants.APP_NAME);

        setSize(
                Constants.APP_WIDTH,
                Constants.APP_HEIGHT
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

    }

    //============================================================
    // Create Components
    //============================================================

    private void initializeComponents() {

        mainPanel = new JPanel(new GridLayout(1,2));

        leftPanel = new JPanel();

        rightPanel = new JPanel();

        titleLabel = new JLabel("MoneyFlow");

        subTitleLabel = new JLabel("Personal Finance Tracker");

        welcomeLabel = new JLabel("Welcome Back");

        usernameLabel = new JLabel("Username");

        passwordLabel = new JLabel("Password");

        usernameField = new RoundedTextField(20);

        passwordField = new RoundedPasswordField(20);

        loginButton = new RoundedButton("Login");

    }

    //============================================================
    // Build User Interface
    //============================================================

    private void buildUI() {

        buildLeftPanel();

        buildRightPanel();

        mainPanel.add(leftPanel);

        mainPanel.add(rightPanel);

        add(mainPanel);

    }

    //============================================================
    // Left Branding Panel
    //============================================================

    private void buildLeftPanel() {

        leftPanel.setBackground(AppColors.SIDEBAR);

        leftPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(10,30,10,30);

        titleLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                40
        ));

        titleLabel.setForeground(Color.WHITE);

        subTitleLabel.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                18
        ));

        subTitleLabel.setForeground(new Color(220,220,220));

        JLabel description = new JLabel(
                "<html>" +
                        "Track your income, expenses,<br>" +
                        "savings and financial reports<br>" +
                        "</html>"
        );

        description.setForeground(Color.WHITE);

        description.setFont(AppFonts.NORMAL);

        gbc.gridy = 0;
        leftPanel.add(titleLabel, gbc);

        gbc.gridy++;

        leftPanel.add(subTitleLabel, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(35,30,10,30);

        leftPanel.add(description, gbc);

    }

    //============================================================
    // Right Login Panel
    //============================================================

    private void buildRightPanel() {

        rightPanel.setBackground(AppColors.BACKGROUND);

        rightPanel.setLayout(new GridBagLayout());

        JPanel loginCard = new JPanel();

        loginCard.setBackground(Color.WHITE);

        loginCard.setPreferredSize(new Dimension(420,430));

        loginCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                AppColors.BORDER
                        ),
                        new EmptyBorder(
                                35,
                                35,
                                35,
                                35
                        )
                )
        );

        loginCard.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(10,0,10,0);

        welcomeLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                28
        ));

        usernameLabel.setFont(AppFonts.NORMAL);

        passwordLabel.setFont(AppFonts.NORMAL);

        usernameLabel.setForeground(AppColors.TEXT_SECONDARY);

        passwordLabel.setForeground(AppColors.TEXT_SECONDARY);

        gbc.gridy = 0;

        loginCard.add(welcomeLabel, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(30,0,5,0);

        loginCard.add(usernameLabel, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(0,0,15,0);

        loginCard.add(usernameField, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(10,0,5,0);

        loginCard.add(passwordLabel, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(0,0,30,0);

        loginCard.add(passwordField, gbc);

        gbc.gridy++;

        gbc.insets = new Insets(15,0,0,0);

        loginCard.add(loginButton, gbc);

        rightPanel.add(loginCard);

    }

    //============================================================
    // Register Events
    //============================================================

    private void registerEvents() {

        loginButton.addActionListener(e -> performLogin());

        usernameField.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }

            }

        });

        passwordField.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }

            }

        });

    }

    //============================================================
    // Login Logic
    //============================================================

    private void performLogin() {

        String username = usernameField.getText().trim();

        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login",
                    JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        User user = loginManager.login(username, password);

        if (user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");

            passwordField.requestFocus();

            return;

        }

        JOptionPane.showMessageDialog(
                this,
                "Welcome, " + user.getFullName() + "!",
                "Login Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        dispose();

        SwingUtilities.invokeLater(() -> {

            MainFrame mainFrame = new MainFrame(user);

            mainFrame.setVisible(true);

        });

    }

    //============================================================
    // Test Main Method
    //============================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception ignored) {
            }

            new LoginFrame().setVisible(true);

        });

    }

}