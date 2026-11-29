
package com.clothingstore.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;

public class AdminFrame extends JFrame {

    // ==============================
    // COLORS
    // ==============================

    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color PRIMARY_LIGHT = new Color(48, 86, 135);
    private final Color BACKGROUND = new Color(244, 246, 250);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(55, 65, 81);
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);
    private final Color RED = new Color(190, 65, 65);

    // ==============================
    // FONTS
    // ==============================

    private final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 22);

    private final Font HEADING_FONT =
            new Font("Arial", Font.BOLD, 25);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font MENU_FONT =
            new Font("Arial", Font.BOLD, 14);

    // ==============================
    // USER
    // ==============================

    private String username;

    // ==============================
    // CONSTRUCTOR
    // ==============================

    public AdminFrame(String username) {

        this.username = username;

        setTitle("Clothing Store - Admin Dashboard");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        // Create Sections
        JPanel header = createHeader();
        JPanel sidebar = createSidebar();
        JPanel dashboard = createDashboard();
        JPanel footer = createFooter();

        // Add Sections
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(dashboard, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // ==============================
    // HEADER
    // ==============================

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(PRIMARY);
        header.setPreferredSize(new Dimension(0, 75));

        header.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 25)
        );

        JLabel title = new JLabel("CLOTHING STORE");

        title.setFont(TITLE_FONT);
        title.setForeground(WHITE);

        JLabel user = new JLabel("Administrator: " + username);

        user.setFont(NORMAL_FONT);
        user.setForeground(WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(user, BorderLayout.EAST);

        return header;
    }

    // ==============================
    // SIDEBAR
    // ==============================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());

        sidebar.setBackground(WHITE);
        sidebar.setPreferredSize(new Dimension(210, 0));

        sidebar.setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 0, 1, BORDER
                )
        );

        // Menu Panel
        JPanel menuPanel = new JPanel(
                new GridLayout(6, 1, 0, 8)
        );

        menuPanel.setBackground(WHITE);

        menuPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        JLabel menuTitle = new JLabel("MAIN MENU");

        menuTitle.setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        menuTitle.setForeground(MUTED);

        // Menu Buttons
        JButton dashboardButton =
                createMenuButton("Dashboard", false);

        JButton productsButton =
                createMenuButton("Products", false);

        JButton customersButton =
                createMenuButton("Customers", false);

        JButton salesButton =
                createMenuButton("Sales", false);

        JButton usersButton =
                createMenuButton("Users", false);

        JButton reportsButton =
                createMenuButton("Reports", false);

        menuPanel.add(menuTitle);
        menuPanel.add(dashboardButton);
        menuPanel.add(productsButton);
        menuPanel.add(customersButton);
        menuPanel.add(salesButton);
        menuPanel.add(usersButton);

        // Logout Panel
        JPanel logoutPanel = new JPanel(new BorderLayout());

        logoutPanel.setBackground(WHITE);

        logoutPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 20, 15)
        );

        JButton logoutButton =
                createMenuButton("Logout", false);

        logoutButton.setForeground(RED);

        logoutPanel.add(logoutButton, BorderLayout.CENTER);

        // ==============================
        // ACTIONS
        // ==============================

        dashboardButton.addActionListener(e -> {

            selectMenuButton(
                    dashboardButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            new DashboardFrame().setVisible(true);
        });

        productsButton.addActionListener(e -> {

            selectMenuButton(
                    productsButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            new ProductsFrame().setVisible(true);
        });

        customersButton.addActionListener(e -> {

            selectMenuButton(
                    customersButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            new CustomersFrame().setVisible(true);
        });

        salesButton.addActionListener(e -> {

            selectMenuButton(
                    salesButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            new SalesFrame().setVisible(true);
        });

        usersButton.addActionListener(e -> {

            selectMenuButton(
                    usersButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            new UsersFrame().setVisible(true);
        });

        reportsButton.addActionListener(e -> {

            selectMenuButton(
                    reportsButton,
                    dashboardButton,
                    productsButton,
                    customersButton,
                    salesButton,
                    usersButton,
                    reportsButton
            );

            showMessage("Reports");
        });

        logoutButton.addActionListener(e -> logout());

        sidebar.add(menuPanel, BorderLayout.NORTH);
        sidebar.add(logoutPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    // ==============================
    // SELECT MENU BUTTON
    // ==============================

    private void selectMenuButton(
            JButton selectedButton,
            JButton... buttons) {

        for (JButton button : buttons) {

            button.setBackground(WHITE);
            button.setForeground(TEXT);
        }

        selectedButton.setBackground(PRIMARY);
        selectedButton.setForeground(WHITE);
    }

    // ==============================
    // MENU BUTTON
    // ==============================

    private JButton createMenuButton(
            String text, boolean selected) {

        JButton button = new JButton(text);

        button.setFont(MENU_FONT);

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setMargin(
                new Insets(10, 15, 10, 10)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        if (selected) {

            button.setBackground(PRIMARY);
            button.setForeground(WHITE);

        } else {

            button.setBackground(WHITE);
            button.setForeground(TEXT);
        }

        return button;
    }

    // ==============================
    // DASHBOARD
    // ==============================

    private JPanel createDashboard() {

        JPanel dashboard = new JPanel(new BorderLayout(0, 25));

        dashboard.setBackground(BACKGROUND);

        dashboard.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Dashboard Heading
        JPanel headingPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        headingPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("Dashboard");

        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "Welcome back, " + username
                + ". Here is your store management dashboard."
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        // Information Cards
        JPanel cardsPanel = new JPanel(
                new GridLayout(2, 2, 20, 20)
        );

        cardsPanel.setBackground(BACKGROUND);

        cardsPanel.add(
                createInfoCard(
                        "Products",
                        "Manage products and inventory.",
                        new Color(225, 239, 255),
                        new Color(35, 105, 190)
                )
        );

        cardsPanel.add(
                createInfoCard(
                        "Customers",
                        "Manage customer information.",
                        new Color(225, 245, 235),
                        new Color(35, 145, 95)
                )
        );

        cardsPanel.add(
                createInfoCard(
                        "Sales",
                        "Manage sales and transactions.",
                        new Color(255, 240, 220),
                        new Color(200, 125, 35)
                )
        );

        cardsPanel.add(
                createInfoCard(
                        "Users",
                        "Manage system users and roles.",
                        new Color(239, 230, 255),
                        new Color(115, 75, 175)
                )
        );

        dashboard.add(headingPanel, BorderLayout.NORTH);
        dashboard.add(cardsPanel, BorderLayout.CENTER);

        return dashboard;
    }

    // ==============================
    // INFORMATION CARD
    // ==============================

    private JPanel createInfoCard(
            String title,
            String description,
            Color lightColor,
            Color accentColor) {

        JPanel card = new JPanel(new BorderLayout(0, 12));

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(
                                22, 22, 22, 22
                        )
                )
        );

        // Colored Title
        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        titleLabel.setForeground(accentColor);

        // Description
        JLabel descriptionLabel = new JLabel(
                "<html><div style='width:250px;'>"
                + description
                + "</div></html>"
        );

        descriptionLabel.setFont(NORMAL_FONT);
        descriptionLabel.setForeground(TEXT);

        // Small Category Label
        JLabel categoryLabel = new JLabel("MANAGEMENT");

        categoryLabel.setFont(
                new Font("Arial", Font.BOLD, 10)
        );

        categoryLabel.setForeground(MUTED);

        JPanel content = new JPanel(new BorderLayout(0, 12));

        content.setBackground(WHITE);

        content.add(titleLabel, BorderLayout.NORTH);
        content.add(descriptionLabel, BorderLayout.CENTER);

        JPanel bottom = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        bottom.setBackground(WHITE);
        bottom.add(categoryLabel);

        card.add(content, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

    // ==============================
    // FOOTER
    // ==============================

    private JPanel createFooter() {

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        footer.setBackground(WHITE);

        footer.setBorder(
                BorderFactory.createMatteBorder(
                        1, 0, 0, 0, BORDER
                )
        );

        footer.setPreferredSize(new Dimension(0, 40));

        JLabel text = new JLabel(
                "Clothing Store Management System  |  Version 1.0"
        );

        text.setFont(
                new Font("Arial", Font.PLAIN, 11)
        );

        text.setForeground(MUTED);

        footer.add(text);

        return footer;
    }

    // ==============================
    // TEMPORARY MESSAGE
    // ==============================

    private void showMessage(String section) {

        JOptionPane.showMessageDialog(
                this,
                section + " page will be implemented later.",
                section,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ==============================
    // LOGOUT
    // ==============================

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            dispose();

            new LoginFrame().setVisible(true);
        }
    }

    // ==============================
    // MAIN
    // ==============================

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            new AdminFrame("Admin").setVisible(true);

        });
    }
}
