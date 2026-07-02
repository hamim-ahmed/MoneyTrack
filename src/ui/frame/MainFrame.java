package ui.frame;

import model.User;
import ui.component.SidebarButton;
import util.AppColors;
import util.AppFonts;
import ui.panel.DashboardPanel;
import ui.panel.IncomePanel;
import ui.panel.ExpensePanel;
import ui.panel.StatisticsPanel;
import ui.panel.ProfilePanel;
//import ui.panel.AdminPanel;
import ui.panel.UsersPanel;
import javax.swing.text.DateFormatter;
import java.text.SimpleDateFormat;
import util.ApplicationFilter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Main Application Window
 * ------------------------------------------------------------
 */
public class MainFrame extends JFrame {

    //==========================================================
    // Logged In User
    //==========================================================

    private final User currentUser;

    //==========================================================
    // Main Panels
    //==========================================================

    private JPanel rootPanel;

    private JPanel sidebarPanel;

    private JPanel topPanel;

    private JPanel contentPanel;

    private DashboardPanel dashboardPanel;

    private IncomePanel incomePanel;

    private ExpensePanel expensePanel;

    private StatisticsPanel statisticsPanel;

    private ProfilePanel profilePanel;

    private UsersPanel usersPanel;

//    private AdminPanel adminPanel;

    //==========================================================
    // Sidebar Buttons
    //==========================================================

    private SidebarButton dashboardButton;

    private SidebarButton incomeButton;

    private SidebarButton expenseButton;

    private SidebarButton statisticsButton;

    private SidebarButton profileButton;

    private SidebarButton usersButton;

    private SidebarButton logoutButton;

    //==========================================================
    // Top Bar
    //==========================================================

    private JLabel appTitleLabel;

    private JLabel userLabel;

    private JButton refreshButton;

    private JFormattedTextField fromDateField;

    private JFormattedTextField toDateField;

    private JButton applyFilterButton;

    private JButton clearFilterButton;

    //==========================================================
    // Constructor
    //==========================================================

    public MainFrame(User user) {

        currentUser = user;

        initializeFrame();

        initializeComponents();

        buildUI();

        registerEvents();

    }

    //==========================================================
    // Frame Settings
    //==========================================================

    private void initializeFrame() {

        setTitle("MoneyFlow");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setMinimumSize(new Dimension(1200,700));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    //==========================================================
    // Create Components
    //==========================================================

    private void initializeComponents() {

        statisticsPanel = new StatisticsPanel(currentUser);

        rootPanel = new JPanel(new BorderLayout());

        sidebarPanel = new JPanel();

        topPanel = new JPanel();

        contentPanel = new JPanel(new CardLayout());

        dashboardPanel = new DashboardPanel(currentUser);

        incomePanel = new IncomePanel(currentUser);

        expensePanel = new ExpensePanel(currentUser);

        profilePanel = new ProfilePanel(currentUser);

        usersPanel = new UsersPanel(currentUser);



        dashboardButton = new SidebarButton("Dashboard");

        incomeButton = new SidebarButton("Income");

        expenseButton = new SidebarButton("Expense");

        statisticsButton = new SidebarButton("Statistics");

        profileButton = new SidebarButton("Profile");

        usersButton = new SidebarButton("Users");

        usersButton.setVisible(
                currentUser.getRole() == model.enums.UserRole.ADMIN
        );

        logoutButton = new SidebarButton("Logout");

        appTitleLabel = new JLabel("MoneyFlow");

        userLabel = new JLabel(
                "Welcome, " + currentUser.getFullName()
        );

        refreshButton = new JButton("↻ Refresh");

        DateFormatter formatter =
                new DateFormatter(
                        new SimpleDateFormat("yyyy-MM-dd")
                );

        fromDateField =
                new JFormattedTextField(formatter);

        toDateField =
                new JFormattedTextField(formatter);

        fromDateField.setColumns(10);

        toDateField.setColumns(10);

        applyFilterButton =
                new JButton("Apply");

        clearFilterButton =
                new JButton("Clear");

    }


    //==========================================================
    // Build User Interface
    //==========================================================

    private void buildUI() {

        buildSidebar();

        buildTopPanel();

        buildContentPanel();

        rootPanel.add(sidebarPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(topPanel, BorderLayout.NORTH);

        centerPanel.add(contentPanel, BorderLayout.CENTER);

        rootPanel.add(centerPanel, BorderLayout.CENTER);

        add(rootPanel);
        showPage("Dashboard");

    }

    //==========================================================
    // Sidebar
    //==========================================================

    private void buildSidebar() {

        sidebarPanel.setBackground(AppColors.SIDEBAR);

        sidebarPanel.setPreferredSize(new Dimension(240, 0));

        sidebarPanel.setLayout(new BorderLayout());

        JPanel menuPanel = new JPanel();

        menuPanel.setOpaque(false);

        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        menuPanel.setBorder(new EmptyBorder(30, 15, 30, 15));

        JLabel logo = new JLabel("MoneyFlow");

        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));

        logo.setForeground(Color.WHITE);

        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        menuPanel.add(logo);

        menuPanel.add(Box.createVerticalStrut(40));

        dashboardButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        incomeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        expenseButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        statisticsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        profileButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        menuPanel.add(dashboardButton);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(incomeButton);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(expenseButton);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(statisticsButton);
        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(profileButton);

        menuPanel.add(Box.createVerticalStrut(8));

        menuPanel.add(usersButton);

        sidebarPanel.add(menuPanel, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setOpaque(false);

        bottomPanel.setBorder(new EmptyBorder(15,15,20,15));

        logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        bottomPanel.add(logoutButton, BorderLayout.CENTER);

        sidebarPanel.add(bottomPanel, BorderLayout.SOUTH);

    }

    //==========================================================
    // Top Panel
    //==========================================================

    private void buildTopPanel() {

        topPanel.setBackground(Color.WHITE);

        topPanel.setPreferredSize(new Dimension(0, 70));

        topPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        topPanel.setLayout(new BorderLayout());

        appTitleLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                24
        ));

        appTitleLabel.setForeground(AppColors.TEXT_PRIMARY);

        userLabel.setFont(AppFonts.NORMAL);

        userLabel.setForeground(AppColors.TEXT_SECONDARY);

        topPanel.add(appTitleLabel, BorderLayout.WEST);

        //topPanel.add(userLabel, BorderLayout.EAST);
        JPanel rightPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.RIGHT,
                        10,
                        0
                )
        );

        rightPanel.setOpaque(false);

        refreshButton.setFocusPainted(false);

        rightPanel.add(new JLabel("From"));

        rightPanel.add(fromDateField);

        rightPanel.add(Box.createHorizontalStrut(5));

        rightPanel.add(new JLabel("To"));

        rightPanel.add(toDateField);

        rightPanel.add(Box.createHorizontalStrut(5));

        rightPanel.add(applyFilterButton);

        rightPanel.add(clearFilterButton);

        rightPanel.add(Box.createHorizontalStrut(10));

        rightPanel.add(refreshButton);

        rightPanel.add(Box.createHorizontalStrut(15));

        rightPanel.add(userLabel);

        topPanel.add(rightPanel, BorderLayout.EAST);

    }

    //==========================================================
    // Content Area
    //==========================================================

    private void buildContentPanel() {

        contentPanel.setBackground(AppColors.BACKGROUND);

        contentPanel.add(
                dashboardPanel,
                "Dashboard"
        );

        contentPanel.add(
                incomePanel,
                "Income"
        );

        contentPanel.add(
                expensePanel,
                "Expense"
        );
        contentPanel.add(
                statisticsPanel,
                "Statistics"
        );
        contentPanel.add(
                profilePanel,
                "Profile"
        );

        contentPanel.add(
                usersPanel,
                "Users"
        );

    }

    //==========================================================
    // Register Events
    //==========================================================

    private void registerEvents() {

        dashboardButton.addActionListener(e -> showPage("Dashboard"));

        incomeButton.addActionListener(e -> showPage("Income"));

        expenseButton.addActionListener(e -> showPage("Expense"));

        statisticsButton.addActionListener(e -> showPage("Statistics"));

        profileButton.addActionListener(e -> showPage("Profile"));

        usersButton.addActionListener(e -> showPage("Users"));

        refreshButton.addActionListener(e -> refreshApplication());

        applyFilterButton.addActionListener(e -> applyDateFilter());

        clearFilterButton.addActionListener(e -> clearDateFilter());

        logoutButton.addActionListener(e -> logout());

        setSelectedButton(dashboardButton);

    }

    //==========================================================
    // Page Navigation
    //==========================================================

    private void showPage(String pageName) {

        CardLayout layout =
                (CardLayout) contentPanel.getLayout();

        switch (pageName) {

            case "Dashboard":
                dashboardPanel.refreshDashboard();
                break;

            case "Statistics":
                statisticsPanel.refreshStatistics();
                break;

            case "Users":
                usersPanel.refreshTable();
                break;

        }

        layout.show(contentPanel, pageName);

        switch (pageName) {

            case "Dashboard":
                setSelectedButton(dashboardButton);
                break;

            case "Income":
                setSelectedButton(incomeButton);
                break;

            case "Expense":
                setSelectedButton(expenseButton);
                break;

            case "Statistics":
                setSelectedButton(statisticsButton);
                break;

            case "Profile":
                setSelectedButton(profileButton);
                break;

            case "Users":
                setSelectedButton(usersButton);
                break;


        }

        appTitleLabel.setText(pageName);

    }

    //==========================================================
    // Sidebar Highlight
    //==========================================================

    private void setSelectedButton(SidebarButton selectedButton) {

        dashboardButton.setSelected(false);

        incomeButton.setSelected(false);

        expenseButton.setSelected(false);

        statisticsButton.setSelected(false);

        profileButton.setSelected(false);

        usersButton.setSelected(false);

        selectedButton.setSelected(true);

    }

    //==========================================================
    // Apply Date Filter
    //==========================================================

    private void applyDateFilter() {

        try {

            LocalDate fromDate =
                    LocalDate.parse(
                            fromDateField.getText().trim()
                    );

            LocalDate toDate =
                    LocalDate.parse(
                            toDateField.getText().trim()
                    );

            if (fromDate.isAfter(toDate)) {

                JOptionPane.showMessageDialog(
                        this,
                        "'From' date cannot be after 'To' date."
                );

                return;

            }

            ApplicationFilter.setDateRange(
                    fromDate,
                    toDate
            );

            refreshApplication();

        }
        catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date.\nUse yyyy-MM-dd"
            );

        }

    }

    //==========================================================
    // Clear Date Filter
    //==========================================================

    private void clearDateFilter() {

        fromDateField.setText("");

        toDateField.setText("");

        ApplicationFilter.clear();

        refreshApplication();

    }

    //==========================================================
    // Refresh Whole Application
    //==========================================================

    private void refreshApplication() {

        dashboardPanel.refreshDashboard();

        incomePanel.refreshTable();

        expensePanel.refreshTable();

        statisticsPanel.refreshStatistics();

        profilePanel.refreshProfile();

        usersPanel.refreshTable();

    }

    //==========================================================
    // Logout
    //==========================================================

    private void logout() {

        int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        dispose();

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame = new LoginFrame();

            frame.setVisible(true);

        });

    }

}