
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

    private final boolean isSuperAdmin;

    public UsersFrame(String role) {

        isSuperAdmin = role.equalsIgnoreCase("SUPERADMIN");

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

        usersTable.removeColumn(
                usersTable.getColumnModel().getColumn(0)
        );

        panel.add(new JScrollPane(usersTable), BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonsPanel() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 15)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        addButton = new JButton(
                isSuperAdmin ? "Add User" : "Add Employee"
        );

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

    private void loadUsers() {

        tableModel.setRowCount(0);

        String sql;

        if (isSuperAdmin) {

            sql = "SELECT id, username, role FROM users " +
                  "WHERE UPPER(role) IN ('ADMIN', 'EMPLOYEE') " +
                  "ORDER BY role, username";

        } else {

            sql = "SELECT id, username, role FROM users " +
                  "WHERE UPPER(role) = 'EMPLOYEE' " +
                  "ORDER BY username";
        }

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

    private void addUser() {

        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        JComboBox<String> roleBox = new JComboBox<>(
                isSuperAdmin
                        ? new String[]{"EMPLOYEE", "ADMIN"}
                        : new String[]{"EMPLOYEE"}
        );

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel("Role:"));
        panel.add(roleBox);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add New User",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        String role = roleBox.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password."
            );

            return;
        }

        String sql =
                "INSERT INTO users (username, password, role) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "User added successfully."
            );

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Could not add user.\n" +
                    "Check whether the username already exists.\n" +
                    e.getMessage()
            );
        }
    }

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

        int userId =
                (int) tableModel.getValueAt(modelRow, 0);

        String role =
                tableModel.getValueAt(modelRow, 2).toString();

        if (role.equalsIgnoreCase("ADMIN") && !isSuperAdmin) {

            JOptionPane.showMessageDialog(
                    this,
                    "Only SuperAdmin can edit Admin accounts."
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
                "Edit User",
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

            sql = isSuperAdmin
                    ? "UPDATE users SET username = ? " +
                      "WHERE id = ? AND UPPER(role) IN ('ADMIN', 'EMPLOYEE')"
                    : "UPDATE users SET username = ? " +
                      "WHERE id = ? AND UPPER(role) = 'EMPLOYEE'";

        } else {

            sql = isSuperAdmin
                    ? "UPDATE users SET username = ?, password = ? " +
                      "WHERE id = ? AND UPPER(role) IN ('ADMIN', 'EMPLOYEE')"
                    : "UPDATE users SET username = ?, password = ? " +
                      "WHERE id = ? AND UPPER(role) = 'EMPLOYEE'";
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

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "User updated successfully."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "User could not be updated."
                );
            }

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Error updating user: " + e.getMessage()
            );
        }
    }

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

        int userId =
                (int) tableModel.getValueAt(modelRow, 0);

        String role =
                tableModel.getValueAt(modelRow, 2).toString();

        String username =
                tableModel.getValueAt(modelRow, 1).toString();

        if (role.equalsIgnoreCase("ADMIN") && !isSuperAdmin) {

            JOptionPane.showMessageDialog(
                    this,
                    "Only SuperAdmin can delete Admin accounts."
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

        String sql = isSuperAdmin
                ? "DELETE FROM users WHERE id = ? " +
                  "AND UPPER(role) IN ('ADMIN', 'EMPLOYEE')"
                : "DELETE FROM users WHERE id = ? " +
                  "AND UPPER(role) = 'EMPLOYEE'";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "User deleted successfully."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "User could not be deleted."
                );
            }

            loadUsers();

        } catch (SQLException e) {

            showError(
                    "Error deleting user: " + e.getMessage()
            );
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
