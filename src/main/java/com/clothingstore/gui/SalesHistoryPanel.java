
package com.clothingstore.gui;

import com.clothingstore.model.Sale;
import com.clothingstore.database.SaleDAO;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class SalesHistoryPanel extends JPanel {

    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color BACKGROUND = new Color(244, 246, 250);
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font HEADING_FONT =
            new Font("Arial", Font.BOLD, 25);

    private JTable historyTable;
    private DefaultTableModel historyModel;

    private SaleDAO saleDAO;

    public SalesHistoryPanel() {

        saleDAO = new SaleDAO();

        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);

        setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // HEADING
        JPanel headingPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        headingPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("Sales History");

        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "View your previous sales."
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        // TABLE
        String[] columns = {
            "Sale ID",
            "Date",
            "Total"
        };

        historyModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(historyModel);

        historyTable.setRowHeight(28);
        historyTable.setFont(NORMAL_FONT);

        historyTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(historyTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        // OPEN DETAILS WHEN CLICKING A ROW
        historyTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = historyTable.getSelectedRow();

                if (selectedRow != -1) {

                    int saleId = Integer.parseInt(
                            historyModel.getValueAt(
                                    selectedRow, 0
                            ).toString()
                    );

                    double saleTotal = Double.parseDouble(
                            historyModel.getValueAt(
                                    selectedRow, 2
                            ).toString()
                    );

                    SaleDetailsFrame detailsFrame =
                            new SaleDetailsFrame(saleId, saleTotal);

                    detailsFrame.setVisible(true);
                }
            }
        });

        add(headingPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadSales();
    }

    // LOAD SALES FROM DATABASE
    public void loadSales() {

        historyModel.setRowCount(0);

        List<Sale> sales = saleDAO.getAllSales();

        for (Sale sale : sales) {

            historyModel.addRow(new Object[]{
                sale.getId(),
                sale.getDate(),
                String.format(
                        Locale.US,
                        "%.2f",
                        sale.getTotal()
                )
            });
        }

        System.out.println(
                "Sales History Loaded: " + sales.size()
        );
    }
}
