
package com.clothingstore.gui;

import com.clothingstore.database.DatabaseManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;

public class DashboardFrame extends JFrame {

    private JLabel productsValue;
    private JLabel salesValue;
    private JLabel revenueValue;
    private JLabel employeesValue;

    private DefaultTableModel lowStockModel;
    private DefaultTableModel recentSalesModel;

    public DashboardFrame() {

        setTitle("Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        loadDashboardData();
    }

    // Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 5, 20));

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadDashboardData());

        panel.add(title, BorderLayout.WEST);
        panel.add(refreshButton, BorderLayout.EAST);

        return panel;
    }

    // Main Panel
    private JPanel createMainPanel() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        mainPanel.add(createCardsPanel(), BorderLayout.NORTH);
        mainPanel.add(createTablesPanel(), BorderLayout.CENTER);

        return mainPanel;
    }

    // Statistics Cards
    private JPanel createCardsPanel() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 15, 15));

        productsValue = new JLabel("0");
        salesValue = new JLabel("0");
        revenueValue = new JLabel("0.00");
        employeesValue = new JLabel("0");

        panel.add(createCard("Total Products", productsValue));
        panel.add(createCard("Total Invoices", salesValue));
        panel.add(createCard("Total Revenue", revenueValue));
        panel.add(createCard("Employees", employeesValue));

        return panel;
    }

    // Create One Card
    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        value.setFont(new Font("Arial", Font.BOLD, 25));

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(value);

        return card;
    }

    // Tables Panel
    private JPanel createTablesPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));

        // Low Stock Table
        lowStockModel = new DefaultTableModel(
                new String[]{"Product Name", "Quantity"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable lowStockTable = new JTable(lowStockModel);

        JPanel lowStockPanel = new JPanel(new BorderLayout());
        lowStockPanel.setBorder(
                BorderFactory.createTitledBorder("Low Stock Products")
        );

        lowStockPanel.add(
                new JScrollPane(lowStockTable),
                BorderLayout.CENTER
        );

        // Recent Sales Table
        recentSalesModel = new DefaultTableModel(
                new String[]{"Sale ID", "Date", "Total"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable recentSalesTable = new JTable(recentSalesModel);

        JPanel recentSalesPanel = new JPanel(new BorderLayout());
        recentSalesPanel.setBorder(
                BorderFactory.createTitledBorder("Recent Sales")
        );

        recentSalesPanel.add(
                new JScrollPane(recentSalesTable),
                BorderLayout.CENTER
        );

        panel.add(lowStockPanel);
        panel.add(recentSalesPanel);

        return panel;
    }

    // Load All Dashboard Data
    private void loadDashboardData() {

        String productsSQL =
                "SELECT COUNT(*) FROM products";

        String salesSQL =
                "SELECT COUNT(*), COALESCE(SUM(total), 0) FROM sales";

        String employeesSQL =
                "SELECT COUNT(*) FROM users WHERE UPPER(role) = 'EMPLOYEE'";

        String lowStockSQL =
                "SELECT name, quantity FROM products " +
                "WHERE quantity <= 5 ORDER BY quantity ASC";

        String recentSalesSQL =
                "SELECT id, sale_date, total FROM sales " +
                "ORDER BY id DESC LIMIT 5";

        try (Connection con = DatabaseManager.getConnection()) {

            // Total Products
            try (PreparedStatement ps =
                         con.prepareStatement(productsSQL);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    productsValue.setText(
                            String.valueOf(rs.getInt(1))
                    );
                }
            }

            // Total Invoices and Revenue
            try (PreparedStatement ps =
                         con.prepareStatement(salesSQL);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    salesValue.setText(
                            String.valueOf(rs.getInt(1))
                    );

                    NumberFormat formatter =
                            NumberFormat.getNumberInstance(Locale.US);

                    formatter.setMinimumFractionDigits(2);
                    formatter.setMaximumFractionDigits(2);

                    revenueValue.setText(
                            formatter.format(rs.getDouble(2))
                    );
                }
            }

            // Total Employees
            try (PreparedStatement ps =
                         con.prepareStatement(employeesSQL);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    employeesValue.setText(
                            String.valueOf(rs.getInt(1))
                    );
                }
            }

            // Low Stock Products
            lowStockModel.setRowCount(0);

            try (PreparedStatement ps =
                         con.prepareStatement(lowStockSQL);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    lowStockModel.addRow(new Object[]{
                            rs.getString("name"),
                            rs.getInt("quantity")
                    });
                }
            }

            // Recent Sales
            recentSalesModel.setRowCount(0);

            try (PreparedStatement ps =
                         con.prepareStatement(recentSalesSQL);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    recentSalesModel.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getDate("sale_date"),
                            rs.getDouble("total")
                    });
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading dashboard data:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new DashboardFrame().setVisible(true);
        });
    }
}
