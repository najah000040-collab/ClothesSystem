
package com.clothingstore.gui;

import com.clothingstore.database.SaleDAO;
import com.clothingstore.model.Sale;
import com.clothingstore.model.SaleItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.Locale;

public class SalesFrame extends JFrame {

    private final SaleDAO saleDAO = new SaleDAO();

    private JLabel totalSalesLabel;
    private JLabel totalInvoicesLabel;

    private JTable salesTable;
    private DefaultTableModel salesModel;

    private JTable detailsTable;
    private DefaultTableModel detailsModel;

    private JButton viewInvoiceButton;
    private JButton cancelSaleButton;

    public SalesFrame() {

        setTitle("Sales Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);

        loadSales();
    }

    // ================= HEADER =================

    private JPanel createHeaderPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 10, 20)
        );

        JLabel title = new JLabel("Sales Management");

        title.setFont(new Font("Arial", Font.BOLD, 28));

        panel.add(title, BorderLayout.WEST);

        JButton refreshButton = new JButton("Refresh");

        refreshButton.addActionListener(e -> loadSales());

        panel.add(refreshButton, BorderLayout.EAST);

        return panel;
    }

    // ================= CONTENT =================

    private JPanel createContentPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        panel.add(createSummaryPanel(), BorderLayout.NORTH);
        panel.add(createTablesPanel(), BorderLayout.CENTER);

        return panel;
    }

    // ================= SUMMARY =================

    private JPanel createSummaryPanel() {

        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 0));

        JPanel salesCard = createCard("Total Sales");

        totalSalesLabel = new JLabel("0.00");

        totalSalesLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        salesCard.add(totalSalesLabel);

        JPanel invoicesCard = createCard("Total Invoices");

        totalInvoicesLabel = new JLabel("0");

        totalInvoicesLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        invoicesCard.add(totalInvoicesLabel);

        panel.add(salesCard);
        panel.add(invoicesCard);

        return panel;
    }

    private JPanel createCard(String title) {

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));

        return panel;
    }

    // ================= TABLES =================

    private JPanel createTablesPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Sales Table

        salesModel = new DefaultTableModel(
                new String[]{
                    "Sale ID",
                    "Date",
                    "Total",
                    "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        salesTable = new JTable(salesModel);

        salesTable.setRowHeight(28);

        // Apply Status Colors
        setStatusColors();

        salesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        // Details Table

        detailsModel = new DefaultTableModel(
                new String[]{
                    "Product",
                    "Quantity",
                    "Unit Price",
                    "Subtotal"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        detailsTable = new JTable(detailsModel);

        detailsTable.setRowHeight(28);

        // History Panel

        JPanel historyPanel = new JPanel(new BorderLayout(5, 5));

        JLabel historyTitle = new JLabel("Sales History");

        historyTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        historyPanel.add(historyTitle, BorderLayout.NORTH);

        historyPanel.add(
                new JScrollPane(salesTable),
                BorderLayout.CENTER
        );

        // Details Panel

        JPanel detailsPanel = new JPanel(new BorderLayout(5, 5));

        JLabel detailsTitle = new JLabel("Invoice Details");

        detailsTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        detailsPanel.add(detailsTitle, BorderLayout.NORTH);

        detailsPanel.add(
                new JScrollPane(detailsTable),
                BorderLayout.CENTER
        );

        // Split Pane

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                historyPanel,
                detailsPanel
        );

        splitPane.setResizeWeight(0.55);

        // Buttons

        viewInvoiceButton = new JButton("View Invoice");

        cancelSaleButton = new JButton("Cancel Sale");

        viewInvoiceButton.setEnabled(false);
        cancelSaleButton.setEnabled(false);

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.add(viewInvoiceButton);
        bottomPanel.add(cancelSaleButton);

        panel.add(splitPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Events

        salesTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                showSaleDetails();

                updateButtons();
            }
        });

        viewInvoiceButton.addActionListener(e -> showInvoice());

        cancelSaleButton.addActionListener(e -> cancelSelectedSale());

        return panel;
    }

    // ================= STATUS COLORS =================

    private void setStatusColors() {

        salesTable.getColumnModel().getColumn(3).setCellRenderer(
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component component = super.getTableCellRendererComponent(
                        table,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        column
                );

                if (!isSelected) {

                    if ("Completed".equalsIgnoreCase(String.valueOf(value))) {

                        component.setForeground(new Color(0, 128, 0));

                    } else if ("Cancelled".equalsIgnoreCase(String.valueOf(value))) {

                        component.setForeground(Color.RED);

                    } else {

                        component.setForeground(Color.BLACK);
                    }
                }

                setHorizontalAlignment(SwingConstants.CENTER);

                return component;
            }
        });
    }

    // ================= LOAD SALES =================

    private void loadSales() {

        salesModel.setRowCount(0);
        detailsModel.setRowCount(0);

        viewInvoiceButton.setEnabled(false);
        cancelSaleButton.setEnabled(false);

        List<Sale> sales = saleDAO.getAllSales();

        double totalSales = 0;
        int completedInvoices = 0;

        for (Sale sale : sales) {

            salesModel.addRow(new Object[]{
                sale.getId(),
                sale.getDate(),
                String.format(Locale.US, "%.2f", sale.getTotal()),
                sale.getStatus()
            });

            if ("Completed".equalsIgnoreCase(sale.getStatus())) {

                totalSales += sale.getTotal();
                completedInvoices++;
            }
        }

        totalSalesLabel.setText(
                String.format(Locale.US, "%.2f", totalSales)
        );

        totalInvoicesLabel.setText(
                String.valueOf(completedInvoices)
        );
    }

    // ================= UPDATE BUTTONS =================

    private void updateButtons() {

        int row = salesTable.getSelectedRow();

        if (row == -1) {

            viewInvoiceButton.setEnabled(false);
            cancelSaleButton.setEnabled(false);

            return;
        }

        row = salesTable.convertRowIndexToModel(row);

        String status = salesModel.getValueAt(row, 3).toString();

        viewInvoiceButton.setEnabled(true);

        cancelSaleButton.setEnabled(
                "Completed".equalsIgnoreCase(status)
        );
    }

    // ================= CANCEL SALE =================

    private void cancelSelectedSale() {

        int row = salesTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a sale first."
            );

            return;
        }

        row = salesTable.convertRowIndexToModel(row);

        int saleId = (int) salesModel.getValueAt(row, 0);

        String status = salesModel.getValueAt(row, 3).toString();

        if (!"Completed".equalsIgnoreCase(status)) {

            JOptionPane.showMessageDialog(
                    this,
                    "This sale is already cancelled."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel Sale No. "
                + saleId + "?\nProduct quantities will be restored.",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success = saleDAO.cancelSale(saleId);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Sale cancelled successfully.\nStock has been restored."
            );

            loadSales();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not cancel the sale.\nPlease check the database.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= SALE DETAILS =================

    private void showSaleDetails() {

        int row = salesTable.getSelectedRow();

        detailsModel.setRowCount(0);

        if (row == -1) {
            return;
        }

        row = salesTable.convertRowIndexToModel(row);

        int saleId = (int) salesModel.getValueAt(row, 0);

        List<SaleItem> items = saleDAO.getSaleDetails(saleId);

        for (SaleItem item : items) {

            detailsModel.addRow(new Object[]{
                item.getProduct().getName(),
                item.getQuantity(),
                item.getProduct().getPrice(),
                item.getSubtotal()
            });
        }
    }

    // ================= VIEW INVOICE =================

    private void showInvoice() {

        int row = salesTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a sale first."
            );

            return;
        }

        row = salesTable.convertRowIndexToModel(row);

        int saleId = (int) salesModel.getValueAt(row, 0);

        Sale selectedSale = null;

        List<Sale> sales = saleDAO.getAllSales();

        for (Sale sale : sales) {

            if (sale.getId() == saleId) {

                selectedSale = sale;
                break;
            }
        }

        if (selectedSale == null) {
            return;
        }

        StringBuilder invoice = new StringBuilder();

        invoice.append("CLOTHING STORE\n");
        invoice.append("--------------------------------\n");

        invoice.append("Invoice Number: ")
                .append(selectedSale.getId())
                .append("\n");

        invoice.append("Date: ")
                .append(selectedSale.getDate())
                .append("\n");

        invoice.append("Status: ")
                .append(selectedSale.getStatus())
                .append("\n");

        invoice.append("--------------------------------\n");

        List<SaleItem> items = saleDAO.getSaleDetails(saleId);

        for (SaleItem item : items) {

            invoice.append(item.getProduct().getName())
                    .append(" | ")
                    .append(item.getQuantity())
                    .append(" x ")
                    .append(item.getProduct().getPrice())
                    .append(" = ")
                    .append(item.getSubtotal())
                    .append("\n");
        }

        invoice.append("--------------------------------\n");

        invoice.append("TOTAL: ")
                .append(String.format(
                        Locale.US,
                        "%.2f",
                        selectedSale.getTotal()
                ))
                .append("\n");

        JTextArea textArea = new JTextArea(invoice.toString());

        textArea.setEditable(false);

        textArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(textArea),
                "Invoice",
                JOptionPane.INFORMATION_MESSAGE
        );
    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new SalesFrame().setVisible(true);
        });
    }
}
