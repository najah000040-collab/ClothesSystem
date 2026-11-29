
package com.clothingstore.gui;

import com.clothingstore.database.DatabaseManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsersFrame extends JFrame {

    private JTable usersTable;
    private DefaultTableModel tableModel;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton refreshButton;

    public UsersFrame() {

        setTitle("Users Management");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonsPanel(), BorderLayout.SOUTH);

        loadUsers();
    }

    // Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 10, 20)
        );

        JLabel title = new JLabel("Users Management");
        title.setFont(new Font("Arial", Font.BOLD, 26));

        panel.add(title, BorderLayout.WEST);

        return panel;
    }

    // Users Table
    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Username", "Role"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = new JTable(tableModel);

        usersTable.setRowHeight(30);
        usersTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        // Hide ID Column
        usersTable.removeColumn(
                usersTable.getColumnModel().getColumn(0)
        );

        panel.add(new JScrollPane(usersTable), BorderLayout.CENTER);

        return panel;
    }

    // Buttons
    private JPanel createButtonsPanel() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 15)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        addButton = new JButton("Add Employee");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> addUser());
        editButton.addActionListener(e -> editUser());
        deleteButton.addActionListener(e -> deleteUser());
        refreshButton.addActionListener(e -> loadUsers());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);

        return panel;
    }

    // Load Users
    private void loadUsers() {

        tableModel.setRowCount(0);

        String sql =
                "SELECT id, username, role FROM users " +
                "ORDER BY role, username";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("role")
                });
            }

        } catch (SQLException e) {

            showError("Error loading users: " + e.getMessage());
        }
    }

    // Add Employee
    private void addUser() {

        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add New Employee",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password."
            );

            return;
        }

        String sql =
                "INSERT INTO users (username, password, role) " +
                "VALUES (?, ?, 'EMPLOYEE')";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully."
            );

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Could not add employee.\n" +
                    "Check whether the username already exists.\n" +
                    e.getMessage()
            );
        }
    }

    // Edit Employee
    private void editUser() {

        int selectedRow = usersTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first."
            );

            return;
        }

        int modelRow =
                usersTable.convertRowIndexToModel(selectedRow);

        int userId = (int) tableModel.getValueAt(modelRow, 0);

        String role =
                tableModel.getValueAt(modelRow, 2).toString();

        if (role.equalsIgnoreCase("ADMIN")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Admin account cannot be edited here."
            );

            return;
        }

        String currentUsername =
                tableModel.getValueAt(modelRow, 1).toString();

        JTextField usernameField =
                new JTextField(currentUsername, 15);

        JPasswordField passwordField =
                new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("New Password:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Edit Employee",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String newUsername = usernameField.getText().trim();
        String newPassword =
                new String(passwordField.getPassword());

        if (newUsername.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username cannot be empty."
            );

            return;
        }

        String sql;

        if (newPassword.isEmpty()) {

            sql = "UPDATE users SET username = ? WHERE id = ?";

        } else {

            sql = "UPDATE users SET username = ?, password = ? " +
                  "WHERE id = ?";
        }

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newUsername);

            if (newPassword.isEmpty()) {

                ps.setInt(2, userId);

            } else {

                ps.setString(2, newPassword);
                ps.setInt(3, userId);
            }

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Employee updated successfully."
            );

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Error updating employee: " + e.getMessage()
            );
        }
    }

    // Delete Employee
    private void deleteUser() {

        int selectedRow = usersTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first."
            );

            return;
        }

        int modelRow =
                usersTable.convertRowIndexToModel(selectedRow);

        int userId = (int) tableModel.getValueAt(modelRow, 0);

        String role =
                tableModel.getValueAt(modelRow, 2).toString();

        String username =
                tableModel.getValueAt(modelRow, 1).toString();

        if (role.equalsIgnoreCase("ADMIN")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Admin account cannot be deleted."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + username + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
                "DELETE FROM users WHERE id = ? " +
                "AND UPPER(role) = 'EMPLOYEE'";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee deleted successfully."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee could not be deleted."
                );
            }

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Error deleting employee: " + e.getMessage()
            );
        }
    }

    // Show Error
    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new UsersFrame().setVisible(true);
        });
    }
}
