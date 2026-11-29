
package com.clothingstore.database;

import com.clothingstore.model.Sale;
import com.clothingstore.model.SaleItem;
import com.clothingstore.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SaleDAO {

    // Add New Sale
    public boolean addSale(Sale sale, List<SaleItem> items) {

        String saleSQL =
                "INSERT INTO sales (total, sale_date) VALUES (?, ?)";

        String itemSQL =
                "INSERT INTO sale_items (sale_id, product_id, quantity) VALUES (?, ?, ?)";

        String stockSQL =
                "UPDATE products SET quantity = quantity - ? " +
                "WHERE id = ? AND quantity >= ?";

        try (Connection con = DatabaseManager.getConnection()) {

            con.setAutoCommit(false);

            try {

                int saleId;

                // Insert Sale
                try (PreparedStatement ps = con.prepareStatement(
                        saleSQL, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setDouble(1, sale.getTotal());
                    ps.setDate(2, Date.valueOf(sale.getDate()));

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException("Sale ID not generated");
                        }

                        saleId = rs.getInt(1);
                    }
                }

                // Insert Sale Items and Update Stock
                for (SaleItem item : items) {

                    if (item.getQuantity() <= 0) {
                        throw new SQLException("Invalid quantity");
                    }

                    try (PreparedStatement ps = con.prepareStatement(stockSQL)) {

                        ps.setInt(1, item.getQuantity());
                        ps.setInt(2, item.getProduct().getId());
                        ps.setInt(3, item.getQuantity());

                        if (ps.executeUpdate() == 0) {
                            throw new SQLException("Insufficient stock");
                        }
                    }

                    try (PreparedStatement ps = con.prepareStatement(itemSQL)) {

                        ps.setInt(1, saleId);
                        ps.setInt(2, item.getProduct().getId());
                        ps.setInt(3, item.getQuantity());

                        ps.executeUpdate();
                    }
                }

                con.commit();
                return true;

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Sale Error: " + e.getMessage());
                e.printStackTrace();

                return false;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
            e.printStackTrace();

            return false;
        }
    }

    // Get All Sales
    public List<Sale> getAllSales() {

        List<Sale> sales = new ArrayList<>();

        String sql =
                "SELECT id, total, sale_date " +
                "FROM sales ORDER BY id DESC";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                        rs.getInt("id"),
                        rs.getDouble("total"),
                        rs.getDate("sale_date").toLocalDate()
                );

                sales.add(sale);
            }

            System.out.println("Sales Loaded: " + sales.size());

        } catch (SQLException e) {

            System.out.println("Get Sales Error: " + e.getMessage());
            e.printStackTrace();
        }

        return sales;
    }

    // Get Sale Details
    public List<SaleItem> getSaleDetails(int saleId) {

        List<SaleItem> items = new ArrayList<>();

        String sql =
                "SELECT si.quantity AS sold_quantity, " +
                "p.id AS product_id, " +
                "p.name AS product_name, " +
                "p.price AS product_price, " +
                "p.quantity AS stock_quantity " +
                "FROM sale_items si " +
                "JOIN products p ON si.product_id = p.id " +
                "WHERE si.sale_id = ?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, saleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getDouble("product_price"),
                            rs.getInt("stock_quantity")
                    );

                    SaleItem item = new SaleItem(
                            product,
                            rs.getInt("sold_quantity")
                    );

                    items.add(item);
                }
            }

        } catch (SQLException e) {

            System.out.println("Get Sale Details Error: " + e.getMessage());
            e.printStackTrace();
        }

        return items;
    }
}
