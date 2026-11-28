
package com.clothingstore.database;

import model.Sale;
import model.SaleItem;
import model.Customer;
import model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SaleDAO {

    // 1. Add New Sale
    public void addSale(Sale sale, List<SaleItem> items) {

        String saleSQL =
                "INSERT INTO sales (customer_id, total, sale_date) VALUES (?, ?, ?)";

        String itemSQL =
                "INSERT INTO sale_items (sale_id, product_id, quantity) VALUES (?, ?, ?)";

        String stockSQL =
                "UPDATE products SET quantity = quantity - ? WHERE id = ? AND quantity >= ?";

        try (Connection con = DatabaseManager.getConnection()) {

            con.setAutoCommit(false);

            try {

                int saleId;

                // Insert Sale
                try (PreparedStatement pst =
                        con.prepareStatement(saleSQL, Statement.RETURN_GENERATED_KEYS)) {

                    pst.setInt(1, sale.getCustomer().getId());
                    pst.setDouble(2, sale.getTotal());
                    pst.setDate(3, Date.valueOf(sale.getDate()));

                    pst.executeUpdate();

                    try (ResultSet rs = pst.getGeneratedKeys()) {
                        if (rs.next()) {
                            saleId = rs.getInt(1);
                        } else {
                            throw new SQLException("Sale ID not found!");
                        }
                    }
                }

                // Insert Sale Items and Update Stock
                try (PreparedStatement itemPst = con.prepareStatement(itemSQL);
                     PreparedStatement stockPst = con.prepareStatement(stockSQL)) {

                    for (SaleItem item : items) {

                        int quantity = item.getQuantity();
                        int productId = item.getProduct().getId();

                        if (quantity <= 0) {
                            throw new SQLException("Invalid quantity!");
                        }

                        stockPst.setInt(1, quantity);
                        stockPst.setInt(2, productId);
                        stockPst.setInt(3, quantity);

                        int updated = stockPst.executeUpdate();

                        if (updated == 0) {
                            throw new SQLException("Insufficient stock for product ID: " + productId);
                        }

                        itemPst.setInt(1, saleId);
                        itemPst.setInt(2, productId);
                        itemPst.setInt(3, quantity);

                        itemPst.executeUpdate();
                    }
                }

                con.commit();

                System.out.println("Sale Added Successfully!");

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Get All Sales
    public List<Sale> getAllSales() {

        List<Sale> sales = new ArrayList<>();

        String sql = "SELECT s.id, s.total, s.sale_date, " +
                     "c.id AS customer_id, c.name, c.phone " +
                     "FROM sales s " +
                     "JOIN customers c ON s.customer_id = c.id";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("phone")
                );

                Sale sale = new Sale(
                        rs.getInt("id"),
                        customer,
                        rs.getDouble("total"),
                        rs.getDate("sale_date").toLocalDate()
                );
                
                
                
                
                
                
                

                sales.add(sale);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return sales;
    }

    // 3. Get Sale Details
    public List<SaleItem> getSaleDetails(int saleId) {

        List<SaleItem> items = new ArrayList<>();

        String sql = "SELECT si.quantity, p.id, p.name, p.price, p.quantity " +
                     "FROM sale_items si " +
                     "JOIN products p ON si.product_id = p.id " +
                     "WHERE si.sale_id = ?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, saleId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity")
                    );

                    SaleItem item = new SaleItem(
                            product,
                            rs.getInt("quantity")
                    );

                    items.add(item);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return items;
    }
}
