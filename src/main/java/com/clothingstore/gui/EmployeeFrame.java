
package com.clothingstore.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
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

public class EmployeeFrame extends JFrame {

    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(55, 65, 81);
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);
    private final Color RED = new Color(190, 65, 65);

    private final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 22);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font MENU_FONT =
            new Font("Arial", Font.BOLD, 14);

    private String username;

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JButton newSaleButton;
    private JButton historyButton;

    private SalesHistoryPanel historyPanel;

    public EmployeeFrame(String username) {

        this.username = username;

        setTitle("Clothing Store - Employee");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel header = createHeader();
        JPanel sidebar = createSidebar();
        JPanel footer = createFooter();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        NewSalePanel newSalePanel = new NewSalePanel();

        historyPanel = new SalesHistoryPanel();

        contentPanel.add(newSalePanel, "NEW_SALE");
        contentPanel.add(historyPanel, "HISTORY");

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        cardLayout.show(contentPanel, "NEW_SALE");
    }

    // HEADER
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

        JLabel user = new JLabel("Employee: " + username);
        user.setFont(NORMAL_FONT);
        user.setForeground(WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(user, BorderLayout.EAST);

        return header;
    }

    // SIDEBAR
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());

        sidebar.setBackground(WHITE);
        sidebar.setPreferredSize(new Dimension(210, 0));

        sidebar.setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 0, 1, BORDER
                )
        );

        JPanel menuPanel = new JPanel(
                new GridLayout(3, 1, 0, 8)
        );

        menuPanel.setBackground(WHITE);

        menuPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        JLabel menuTitle = new JLabel("MAIN MENU");
        menuTitle.setFont(new Font("Arial", Font.BOLD, 12));
        menuTitle.setForeground(MUTED);

        newSaleButton = createMenuButton("New Sale", true);
        historyButton = createMenuButton("Sales History", false);

        menuPanel.add(menuTitle);
        menuPanel.add(newSaleButton);
        menuPanel.add(historyButton);

        JPanel logoutPanel = new JPanel(new BorderLayout());
        logoutPanel.setBackground(WHITE);

        logoutPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 20, 15)
        );

        JButton logoutButton = createMenuButton("Logout", false);
        logoutButton.setForeground(RED);

        logoutPanel.add(logoutButton, BorderLayout.CENTER);

        // NEW SALE
        newSaleButton.addActionListener(e -> {

            selectMenuButton(newSaleButton);

            cardLayout.show(contentPanel, "NEW_SALE");
        });

        // SALES HISTORY
        historyButton.addActionListener(e -> {

            selectMenuButton(historyButton);

            // Load sales from database
            historyPanel.loadSales();

            cardLayout.show(contentPanel, "HISTORY");
        });

        logoutButton.addActionListener(e -> logout());

        sidebar.add(menuPanel, BorderLayout.NORTH);
        sidebar.add(logoutPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    // SELECT MENU BUTTON
    private void selectMenuButton(JButton selectedButton) {

        newSaleButton.setBackground(WHITE);
        newSaleButton.setForeground(TEXT);

        historyButton.setBackground(WHITE);
        historyButton.setForeground(TEXT);

        selectedButton.setBackground(PRIMARY);
        selectedButton.setForeground(WHITE);
    }

    // MENU BUTTON
    private JButton createMenuButton(String text, boolean selected) {

        JButton button = new JButton(text);

        button.setFont(MENU_FONT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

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

    // FOOTER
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

        text.setFont(new Font("Arial", Font.PLAIN, 11));
        text.setForeground(MUTED);

        footer.add(text);

        return footer;
    }

    // LOGOUT
    private void logout() {

        int choice = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (choice == javax.swing.JOptionPane.YES_OPTION) {

            dispose();

            new LoginFrame().setVisible(true);
        }
    }

    // MAIN FOR TESTING
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new EmployeeFrame("Employee").setVisible(true);
        });
    }
}
