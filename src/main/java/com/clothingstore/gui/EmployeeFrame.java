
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class EmployeeFrame extends JFrame {

    // COLORS
    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color BACKGROUND = new Color(244, 246, 250);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(55, 65, 81);
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);
    private final Color RED = new Color(190, 65, 65);

    // FONTS
    private final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 22);

    private final Font HEADING_FONT =
            new Font("Arial", Font.BOLD, 25);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font MENU_FONT =
            new Font("Arial", Font.BOLD, 14);

    // USER
    private String username;

    // CARD LAYOUT
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // MENU BUTTONS
    private JButton newSaleButton;
    private JButton historyButton;

    // CONSTRUCTOR
    public EmployeeFrame(String username) {

        this.username = username;

        setTitle("Clothing Store - Employee");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        JPanel header = createHeader();
        JPanel sidebar = createSidebar();
        JPanel footer = createFooter();

        // Content with CardLayout
        cardLayout = new CardLayout();

        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND);

        contentPanel.add(createNewSalePage(), "NEW_SALE");
        contentPanel.add(createSalesHistoryPage(), "HISTORY");

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        // Show New Sale when opening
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

        // LOGOUT
        JPanel logoutPanel = new JPanel(new BorderLayout());

        logoutPanel.setBackground(WHITE);

        logoutPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 20, 15)
        );

        JButton logoutButton = createMenuButton("Logout", false);
        logoutButton.setForeground(RED);

        logoutPanel.add(logoutButton, BorderLayout.CENTER);

        // BUTTON ACTIONS

        newSaleButton.addActionListener(e -> {

            selectMenuButton(newSaleButton);

            cardLayout.show(contentPanel, "NEW_SALE");
        });

        historyButton.addActionListener(e -> {

            selectMenuButton(historyButton);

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

    // NEW SALE PAGE
    private JPanel createNewSalePage() {

        JPanel page = new JPanel(new BorderLayout(0, 20));

        page.setBackground(BACKGROUND);

        page.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // HEADING
        JPanel headingPanel = new JPanel(new BorderLayout(0, 8));
        headingPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("New Sale");

        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "Create a new sales invoice."
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        // PRODUCT SELECTION
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        selectionPanel.setBackground(WHITE);

        selectionPanel.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        JLabel productLabel = new JLabel("Product:");

        JComboBox<String> productComboBox =
                new JComboBox<>();

        productComboBox.addItem("Select Product");

        productComboBox.setPreferredSize(new Dimension(220, 32));

        JLabel quantityLabel = new JLabel("Quantity:");

        JSpinner quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 100, 1)
        );

        quantitySpinner.setPreferredSize(new Dimension(70, 32));

        JButton addButton = new JButton("Add to Invoice");

        styleActionButton(addButton);

        selectionPanel.add(productLabel);
        selectionPanel.add(productComboBox);
        selectionPanel.add(quantityLabel);
        selectionPanel.add(quantitySpinner);
        selectionPanel.add(addButton);

        // INVOICE TABLE
        String[] columns = {
            "Product",
            "Quantity",
            "Unit Price",
            "Subtotal"
        };

        DefaultTableModel model = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable invoiceTable = new JTable(model);

        invoiceTable.setRowHeight(28);
        invoiceTable.setFont(NORMAL_FONT);

        invoiceTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(invoiceTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(BACKGROUND);

        JLabel totalLabel = new JLabel("Total: 0.00");

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        totalLabel.setForeground(PRIMARY);

        JButton completeSaleButton =
                new JButton("Complete Sale");

        styleActionButton(completeSaleButton);

        JPanel totalPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        totalPanel.setBackground(BACKGROUND);

        totalPanel.add(totalLabel);
        totalPanel.add(completeSaleButton);

        bottomPanel.add(totalPanel, BorderLayout.EAST);

        // PAGE CONTENT
        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));

        centerPanel.setBackground(BACKGROUND);

        centerPanel.add(selectionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        page.add(headingPanel, BorderLayout.NORTH);
        page.add(centerPanel, BorderLayout.CENTER);
        page.add(bottomPanel, BorderLayout.SOUTH);

        return page;
    }

    // SALES HISTORY PAGE
    private JPanel createSalesHistoryPage() {

        JPanel page = new JPanel(new BorderLayout(0, 20));

        page.setBackground(BACKGROUND);

        page.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel heading = new JLabel("Sales History");

        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "View your previous sales."
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        JPanel headingPanel = new JPanel(new BorderLayout(0, 8));

        headingPanel.setBackground(BACKGROUND);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        String[] columns = {
            "Sale ID",
            "Date",
            "Total"
        };

        DefaultTableModel model = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable historyTable = new JTable(model);

        historyTable.setRowHeight(28);
        historyTable.setFont(NORMAL_FONT);

        historyTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(historyTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        page.add(headingPanel, BorderLayout.NORTH);
        page.add(scrollPane, BorderLayout.CENTER);

        return page;
    }

    // ACTION BUTTON STYLE
    private void styleActionButton(JButton button) {

        button.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        button.setBackground(PRIMARY);
        button.setForeground(WHITE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setMargin(
                new Insets(9, 15, 9, 15)
        );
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
