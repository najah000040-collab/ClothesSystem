
package com.clothingstore.database;

import com.clothingstore.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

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
