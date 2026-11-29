
package com.clothingstore.database;

import com.clothingstore.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // Add Product
    public boolean addProduct(String name, double price, int quantity) {

        String sql = "INSERT INTO products (name, price, quantity) VALUES (?, ?, ?)";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, quantity);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error adding product: " + e.getMessage());
            return false;
        }
    }

    // Get All Products
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );

                products.add(product);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving products: " + e.getMessage());
        }

        return products;
    }

    // Update Product
    public boolean updateProduct(int id, String name, double price, int quantity) {

        String sql = "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, quantity);
            pst.setInt(4, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updating product: " + e.getMessage());
            return false;
        }
    }

    // Delete Product
    public boolean deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting product: " + e.getMessage());
            return false;
        }
    }
}
