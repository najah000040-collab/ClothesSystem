
package com.clothingstore.database;

import com.clothingstore.model.Sale;
import com.clothingstore.model.SaleItem;
import com.clothingstore.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles database operations related to sales and sale items.
 * Provides methods to create sales, retrieve sales information,
 * retrieve sale details, and cancel sales.
 *
 * @author Najah
 
 */
public class SaleDAO {

    /**
     * Adds a new sale to the database and updates product stock.
     * Uses a database transaction to ensure that all operations
     * are completed successfully or rolled back.
     *
     * @param sale the sale information to be stored
     * @param items the list of products and quantities included in the sale
     * @return true if the sale was added successfully, false otherwise
     */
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

    /**
     * Retrieves all sales from the database, ordered by their IDs
     * in descending order.
     *
     * @return a list containing all sales
     */
    public List<Sale> getAllSales() {

        List<Sale> sales = new ArrayList<>();

        String sql =
                "SELECT id, total, sale_date, status " +
                "FROM sales ORDER BY id DESC";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                        rs.getInt("id"),
                        rs.getDouble("total"),
                        rs.getDate("sale_date").toLocalDate(),
                        rs.getString("status")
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

    /**
     * Retrieves the details of a specific sale, including
     * the products and quantities associated with it.
     *
     * @param saleId the ID of the sale whose details are requested
     * @return a list of sale items belonging to the specified sale
     */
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

    /**
     * Cancels a completed sale and restores the quantities
     * of its products to the inventory.
     * Uses a database transaction to ensure that all changes
     * are completed successfully or rolled back.
     *
     * @param saleId the ID of the sale to be cancelled
     * @return true if the sale was cancelled successfully,
     *         false otherwise
     */
    public boolean cancelSale(int saleId) {

        String checkSQL =
                "SELECT status FROM sales WHERE id = ? FOR UPDATE";

        String itemsSQL =
                "SELECT product_id, quantity " +
                "FROM sale_items WHERE sale_id = ?";

        String restoreStockSQL =
                "UPDATE products SET quantity = quantity + ? WHERE id = ?";

        String cancelSQL =
                "UPDATE sales SET status = 'Cancelled' " +
                "WHERE id = ? AND status = 'Completed'";

        try (Connection con = DatabaseManager.getConnection()) {

            con.setAutoCommit(false);

            try {

                try (PreparedStatement ps = con.prepareStatement(checkSQL)) {

                    ps.setInt(1, saleId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException("Sale not found");
                        }

                        String status = rs.getString("status");

                        if (!"Completed".equals(status)) {
                            throw new SQLException("Sale is already cancelled");
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(itemsSQL)) {

                    ps.setInt(1, saleId);

                    try (ResultSet rs = ps.executeQuery()) {

                        while (rs.next()) {

                            int productId = rs.getInt("product_id");
                            int quantity = rs.getInt("quantity");

                            try (PreparedStatement stockPS =
                                    con.prepareStatement(restoreStockSQL)) {

                                stockPS.setInt(1, quantity);
                                stockPS.setInt(2, productId);

                                if (stockPS.executeUpdate() == 0) {
                                    throw new SQLException(
                                            "Product not found: " + productId
                                    );
                                }
                            }
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(cancelSQL)) {

                    ps.setInt(1, saleId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Could not cancel sale");
                    }
                }

                con.commit();

                System.out.println("Sale Cancelled Successfully: " + saleId);

                return true;

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Cancel Sale Error: " + e.getMessage());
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
}
