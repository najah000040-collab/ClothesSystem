
package com.clothingstore.database;

import model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // Add Customer
    public void addCustomer(String name, String phone) {

        String sql = "INSERT INTO customers (name, phone) VALUES (?, ?)";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, phone);

            pst.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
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

                Customer c = new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone")
                );

                customers.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return customers;
    }
    
    
    
    // Update Customer
    public void updateCustomer(int id, String name, String phone) {

        String sql = "UPDATE customers SET name=?, phone=? WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, phone);
            pst.setInt(3, id);

            pst.executeUpdate();

            System.out.println("Customer Updated Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Customer
    public void deleteCustomer(int id) {

        String sql = "DELETE FROM customers WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            pst.executeUpdate();

            System.out.println("Customer Deleted Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    
}
