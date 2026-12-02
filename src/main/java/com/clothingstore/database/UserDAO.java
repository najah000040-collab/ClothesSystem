
package com.clothingstore.database;

import com.clothingstore.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Handles database operations related to user accounts.
 * Provides methods for user authentication and retrieving user roles.
 *
 * @author Najah

 */
public class UserDAO {

    /**
     * Authenticates a user using the provided username and password.
     * Returns a Manager or Employee object depending on the user's role.
     *
     * @param username the username entered by the user
     * @param password the password entered by the user
     * @return a User object if authentication is successful, or null otherwise
     */
    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int id = rs.getInt("id");
                    String user = rs.getString("username");
                    String pass = rs.getString("password");
                    String role = rs.getString("role");

                    if (role.equalsIgnoreCase("ADMIN") ||
                        role.equalsIgnoreCase("SUPERADMIN")) {

                        return new com.clothingstore.model.Manager(
                                id, user, pass, user
                        );
                    }

                    if (role.equalsIgnoreCase("EMPLOYEE")) {

                        return new com.clothingstore.model.Employee(
                                id, user, pass, user
                        );
                    }
                }

            }

        } catch (SQLException e) {

            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }

    /**
     * Retrieves the role assigned to a user from the database.
     *
     * @param username the username whose role is requested
     * @return the user's role if found, or null otherwise
     */
    public String getUserRole(String username) {

        String sql = "SELECT role FROM users WHERE username = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("role");
                }
            }

        } catch (SQLException e) {
            System.out.println("Get User Role Error: " + e.getMessage());
        }

        return null;
    }

}
