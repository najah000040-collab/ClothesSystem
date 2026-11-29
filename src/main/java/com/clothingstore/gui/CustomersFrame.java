
package com.clothingstore.gui;

import com.clothingstore.database.CustomerDAO;
import com.clothingstore.model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CustomersFrame extends JFrame {

    // Colors
    private final Color PRIMARY_COLOR = new Color(40, 55, 80);
    private final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private final Color BUTTON_COLOR = new Color(52, 152, 219);

    // Database
    private final CustomerDAO customerDAO = new CustomerDAO();

    // Components
    private JTextField nameField;
    private JTextField phoneField;

    private JTable customersTable;
    private DefaultTableModel tableModel;

    // Store customer IDs internally
    private int selectedCustomerId = -1;
    private List<Integer> customerIds = new ArrayList<>();

    public CustomersFrame() {

        setTitle("Customers Management");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(BACKGROUND_COLOR);

        createUI();
        loadCustomers();
    }

    // Create Interface
    private void createUI() {

        add(createHeader(), BorderLayout.NORTH);
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
    }

    // Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JLabel title = new JLabel("Customers Management");

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(title);

        return panel;
    }

    // Form Panel
    private JPanel createFormPanel() {

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(15, 15, 15, 15),
                        BorderFactory.createTitledBorder("Customer Information")
                )
        );

        nameField = new JTextField(15);
        phoneField = new JTextField(15);

        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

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

        addButton.addActionListener(e -> addCustomer());
        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadCustomers());

        backButton.addActionListener(e -> dispose());

        return panel;
    }

    // Create Button
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));

        return button;
    }

    // Table Panel
    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 10, 10)
        );

        String[] columns = {
            "Customer Name",
            "Phone Number"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customersTable = new JTable(tableModel);

        customersTable.setRowHeight(28);

        customersTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        customersTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        customersTable.getTableHeader().setBackground(PRIMARY_COLOR);
        customersTable.getTableHeader().setForeground(Color.WHITE);

        customersTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selectCustomer();
            }
        });

        JScrollPane scrollPane = new JScrollPane(customersTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // Load Customers
    private void loadCustomers() {

        tableModel.setRowCount(0);
        customerIds.clear();

        selectedCustomerId = -1;

        List<Customer> customers = customerDAO.getAllCustomers();

        for (Customer customer : customers) {

            Object[] row = {
                customer.getName(),
                customer.getPhone()
            };

            tableModel.addRow(row);

            // Store ID separately
            customerIds.add(customer.getId());
        }
    }

    // Select Customer
    private void selectCustomer() {

        int row = customersTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        selectedCustomerId = customerIds.get(row);

        nameField.setText(
                tableModel.getValueAt(row, 0).toString()
        );

        phoneField.setText(
                tableModel.getValueAt(row, 1).toString()
        );
    }

    // Validate Fields
    private boolean validateFields() {

        if (nameField.getText().trim().isEmpty()
                || phoneField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return false;
        }

        return true;
    }

    // Add Customer
    private void addCustomer() {

        if (!validateFields()) {
            return;
        }

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();

        boolean success = customerDAO.addCustomer(name, phone);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer added successfully."
            );

            clearFields();
            loadCustomers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add customer."
            );
        }
    }

    // Update Customer
    private void updateCustomer() {

        if (selectedCustomerId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a customer first."
            );

            return;
        }

        if (!validateFields()) {
            return;
        }

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();

        boolean success = customerDAO.updateCustomer(
                selectedCustomerId,
                name,
                phone
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer updated successfully."
            );

            clearFields();
            loadCustomers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update customer."
            );
        }
    }

    // Delete Customer
    private void deleteCustomer() {

        if (selectedCustomerId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a customer first."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success = customerDAO.deleteCustomer(selectedCustomerId);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer deleted successfully."
            );

            clearFields();
            loadCustomers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete customer."
            );
        }
    }

    // Clear Fields
    private void clearFields() {

        nameField.setText("");
        phoneField.setText("");

        selectedCustomerId = -1;

        customersTable.clearSelection();
    }

    // Main
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CustomersFrame().setVisible(true);
        });
    }
}
