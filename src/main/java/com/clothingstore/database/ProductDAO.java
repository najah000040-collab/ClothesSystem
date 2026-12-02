
package com.clothingstore.database;

import com.clothingstore.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;


/**
 * Handles database operations related to products.
 * Provides methods to add, update, delete, and retrieve products.
 *
 * @author Najah
 */
public class ProductDAO {

    /**
     * Adds a new product to the database.
     *
     * @param name the name of the product
     * @param price the price of the product
     * @param quantity the available quantity of the product
     * @return true if the product was added successfully,
     *         false otherwise
     */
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

    /**
     * Retrieves all products stored in the database.
     *
     * @return a list containing all available products
     */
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

    /**
     * Updates the information of an existing product.
     *
     * @param id the ID of the product to be updated
     * @param name the new name of the product
     * @param price the new price of the product
     * @param quantity the new available quantity of the product
     * @return true if the product was updated successfully,
     *         false otherwise
     */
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

    /**
     * Deletes a product from the database using its ID.
     *
     * @param id the ID of the product to be deleted
     * @return true if the product was deleted successfully,
     *         false otherwise
     */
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
