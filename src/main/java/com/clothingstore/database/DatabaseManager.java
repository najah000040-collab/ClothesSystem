
package com.clothingstore.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

/**
 * Manages the database connection for the Clothing Store Management System.
 * Provides a method to establish a connection to the MySQL database.
 *
 * @author Najah
 */
public class DatabaseManager {

    private static final String URL =
            "jdbc:mysql://localhost:3306/clothing_store_db";

    private static final String USER = "root";

    private static final String PASSWORD = "root";

    /**
     * Establishes and returns a connection to the MySQL database.
     *
     * @return an active database connection
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
