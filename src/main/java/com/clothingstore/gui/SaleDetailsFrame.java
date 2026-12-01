
package com.clothingstore.gui;

import com.clothingstore.database.SaleDAO;
import com.clothingstore.model.SaleItem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class SaleDetailsFrame extends JFrame {

    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color BACKGROUND = new Color(244, 246, 250);
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font HEADING_FONT =
            new Font("Arial", Font.BOLD, 25);

    private JTable detailsTable;
    private DefaultTableModel detailsModel;

    private JLabel totalLabel;

    private SaleDAO saleDAO;

    public SaleDetailsFrame(int saleId, double saleTotal) {

        saleDAO = new SaleDAO();

        setTitle("Sale Details");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BACKGROUND);

        setLayout(new BorderLayout(0, 20));

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(BACKGROUND);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // HEADING
        JPanel headingPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        headingPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("Sale Details");

        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "Details of Sale No. " + saleId
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        // TABLE
        String[] columns = {
            "Product",
            "Quantity",
            "Unit Price",
            "Subtotal"
        };

        detailsModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        detailsTable = new JTable(detailsModel);

        detailsTable.setRowHeight(30);
        detailsTable.setFont(NORMAL_FONT);

        detailsTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(detailsTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        // TOTAL
        JPanel bottomPanel = new JPanel(
                new BorderLayout()
        );

        bottomPanel.setBackground(BACKGROUND);

        totalLabel = new JLabel(
                "Sale Total: " +
                String.format(Locale.US, "%.2f", saleTotal)
        );

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        totalLabel.setForeground(PRIMARY);

        bottomPanel.add(totalLabel, BorderLayout.EAST);

        // ADD COMPONENTS
        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // LOAD SALE DETAILS
        loadSaleDetails(saleId);
    }

    private void loadSaleDetails(int saleId) {

        detailsModel.setRowCount(0);

        List<SaleItem> items =
                saleDAO.getSaleDetails(saleId);

        for (SaleItem item : items) {

            detailsModel.addRow(new Object[]{

                item.getProduct().getName(),

                item.getQuantity(),

                String.format(
                        Locale.US,
                        "%.2f",
                        item.getProduct().getPrice()
                ),

                String.format(
                        Locale.US,
                        "%.2f",
                        item.getSubtotal()
                )
            });
        }
    }
}
