
package com.clothingstore.gui;

import com.clothingstore.database.ProductDAO;
import com.clothingstore.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ProductsFrame extends JFrame {

    // Colors
    private final Color PRIMARY_COLOR = new Color(40, 55, 80);
    private final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private final Color BUTTON_COLOR = new Color(52, 152, 219);

    // Database
    private final ProductDAO productDAO = new ProductDAO();

    // Components
    private JTextField nameField;
    private JTextField priceField;
    private JTextField quantityField;

    private JTable productsTable;
    private DefaultTableModel tableModel;

    // Product ID is stored internally, not displayed
    private int selectedProductId = -1;
    private List<Integer> productIds = new ArrayList<>();

    public ProductsFrame() {

        setTitle("Products Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(BACKGROUND_COLOR);

        createUI();
        loadProducts();
    }

    // Create the main interface
    private void createUI() {

        add(createHeader(), BorderLayout.NORTH);
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
    }

    // Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel title = new JLabel("Products Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(title);

        return panel;
    }

    // Product form
    private JPanel createFormPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15),
                BorderFactory.createTitledBorder("Product Information")
        ));

        nameField = new JTextField(15);
        priceField = new JTextField(15);
        quantityField = new JTextField(15);

        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Price:"));
        panel.add(priceField);

        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        JButton addButton = createButton("Add");
        JButton updateButton = createButton("Update");
        JButton deleteButton = createButton("Delete");
        JButton clearButton = createButton("Clear");
        JButton refreshButton = createButton("Refresh");
        JButton backButton = createButton("Back");

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);
        panel.add(refreshButton);
        panel.add(backButton);

        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadProducts());

        backButton.addActionListener(e -> dispose());

        return panel;
    }

    // Create buttons
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));

        return button;
    }

    // Products table
    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        String[] columns = {
            "Product Name",
            "Price",
            "Quantity"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productsTable = new JTable(tableModel);
        productsTable.setRowHeight(28);
        productsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        productsTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        productsTable.getTableHeader().setBackground(PRIMARY_COLOR);
        productsTable.getTableHeader().setForeground(Color.WHITE);

        productsTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selectProduct();
            }
        });

        JScrollPane scrollPane = new JScrollPane(productsTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // Load products from database
    private void loadProducts() {

        tableModel.setRowCount(0);
        productIds.clear();

        selectedProductId = -1;

        List<Product> products = productDAO.getAllProducts();

        for (Product product : products) {

            Object[] row = {
                product.getName(),
                product.getPrice(),
                product.getQuantity()
            };

            tableModel.addRow(row);

            // Store ID separately
            productIds.add(product.getId());
        }
    }

    // Select product
    private void selectProduct() {

        int row = productsTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        selectedProductId = productIds.get(row);

        nameField.setText(
                tableModel.getValueAt(row, 0).toString()
        );

        priceField.setText(
                tableModel.getValueAt(row, 1).toString()
        );

        quantityField.setText(
                tableModel.getValueAt(row, 2).toString()
        );
    }

    // Validate input fields
    private boolean validateFields() {

        if (nameField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()
                || quantityField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return false;
        }

        try {

            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (!Double.isFinite(price) || price < 0 || quantity < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price and quantity must be valid non-negative numbers."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for price and quantity."
            );

            return false;
        }

        return true;
    }

    // Add product
    private void addProduct() {

        if (!validateFields()) {
            return;
        }

        String name = nameField.getText().trim();
        double price = Double.parseDouble(priceField.getText().trim());
        int quantity = Integer.parseInt(quantityField.getText().trim());

        boolean success = productDAO.addProduct(name, price, quantity);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product added successfully."
            );

            clearFields();
            loadProducts();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add product."
            );
        }
    }

    // Update product
    private void updateProduct() {

        if (selectedProductId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product first."
            );

            return;
        }

        if (!validateFields()) {
            return;
        }

        String name = nameField.getText().trim();
        double price = Double.parseDouble(priceField.getText().trim());
        int quantity = Integer.parseInt(quantityField.getText().trim());

        boolean success = productDAO.updateProduct(
                selectedProductId,
                name,
                price,
                quantity
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product updated successfully."
            );

            clearFields();
            loadProducts();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update product."
            );
        }
    }

    // Delete product
    private void deleteProduct() {

        if (selectedProductId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product first."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success = productDAO.deleteProduct(selectedProductId);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product deleted successfully."
            );

            clearFields();
            loadProducts();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete product."
            );
        }
    }

    // Clear fields
    private void clearFields() {

        nameField.setText("");
        priceField.setText("");
        quantityField.setText("");

        selectedProductId = -1;

        productsTable.clearSelection();
    }

    // Test the window independently
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ProductsFrame().setVisible(true);
        });
    }
}
