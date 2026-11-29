
package com.clothingstore.database;

import com.clothingstore.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // Add Customer
    public boolean addCustomer(String name, String phone) {

        String sql = "INSERT INTO customers (name, phone) VALUES (?, ?)";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, phone);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error adding customer: " + e.getMessage());
            return false;
        }
    }

    // Get All Customers
    public List<Customer> getAllCustomers() {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Customer customer = new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving customers: " + e.getMessage());
        }

        return customers;
    }

    // Update Customer
    public boolean updateCustomer(int id, String name, String phone) {

        String sql = "UPDATE customers SET name=?, phone=? WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, phone);
            pst.setInt(3, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updating customer: " + e.getMessage());
            return false;
        }
    }

    // Delete Customer
    public boolean deleteCustomer(int id) {

        String sql = "DELETE FROM customers WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting customer: " + e.getMessage());
            return false;
        }
    }
}
