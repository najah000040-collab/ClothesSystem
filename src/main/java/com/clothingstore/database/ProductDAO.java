
package com.clothingstore.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductDAO {

    public void addProduct(String name, double price, int quantity) {

        String sql = "INSERT INTO products (name, price, quantity) VALUES (?, ?, ?)";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, quantity);

            pst.executeUpdate();

            System.out.println("Product Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    
    
public List<Product> getAllProducts() {

    List<Product> products = new ArrayList<>();

    String sql = "SELECT * FROM products";

    try (Connection con = DatabaseManager.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            Product p = new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getInt("quantity")
            );

            products.add(p);
        }

    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }

    return products;
}



public void updateProduct(int id, String name, double price, int quantity) {

    String sql = "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";

    try (Connection con = DatabaseManager.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, name);
        pst.setDouble(2, price);
        pst.setInt(3, quantity);
        pst.setInt(4, id);

        pst.executeUpdate();

        System.out.println("Product Updated Successfully!");

    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}


public void deleteProduct(int id) {

    String sql = "DELETE FROM products WHERE id=?";

    try (Connection con = DatabaseManager.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, id);

        pst.executeUpdate();

        System.out.println("Product Deleted Successfully!");

    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
    
}
