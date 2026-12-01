
package com.clothingstore.gui;

import com.clothingstore.database.ProductDAO;
import com.clothingstore.database.SaleDAO;
import com.clothingstore.model.Product;
import com.clothingstore.model.Sale;
import com.clothingstore.model.SaleItem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class NewSalePanel extends JPanel {

    private final Color PRIMARY = new Color(30, 58, 95);
    private final Color BACKGROUND = new Color(244, 246, 250);
    private final Color WHITE = Color.WHITE;
    private final Color MUTED = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 238);

    private final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 14);

    private final Font HEADING_FONT =
            new Font("Arial", Font.BOLD, 25);

    private JComboBox<Product> productComboBox;
    private JSpinner quantitySpinner;

    private JTable invoiceTable;
    private DefaultTableModel invoiceModel;

    private JLabel totalLabel;

    private List<SaleItem> saleItems = new ArrayList<>();

    private ProductDAO productDAO;
    private SaleDAO saleDAO;

    public NewSalePanel() {

        productDAO = new ProductDAO();
        saleDAO = new SaleDAO();

        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);

        setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // HEADING
        JPanel headingPanel = new JPanel(new BorderLayout(0, 8));
        headingPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("New Sale");
        heading.setFont(HEADING_FONT);
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
                "Create a new sales invoice."
        );

        subtitle.setFont(NORMAL_FONT);
        subtitle.setForeground(MUTED);

        headingPanel.add(heading, BorderLayout.NORTH);
        headingPanel.add(subtitle, BorderLayout.CENTER);

        // PRODUCT SELECTION
        JPanel selectionPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        selectionPanel.setBackground(WHITE);

        selectionPanel.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        JLabel productLabel = new JLabel("Product:");

        productComboBox = new JComboBox<>();

        productComboBox.setPreferredSize(
                new Dimension(220, 32)
        );

        productComboBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public java.awt.Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index,
                        isSelected, cellHasFocus
                );

                if (value == null) {
                    setText("Select Product");
                } else if (value instanceof Product) {
                    setText(((Product) value).getName());
                }

                return this;
            }
        });

        loadProducts();

        JLabel quantityLabel = new JLabel("Quantity:");

       
        
        quantitySpinner = new JSpinner(
        new SpinnerNumberModel(1, 1, 100, 1)
        );

        JSpinner.NumberEditor editor =
                new JSpinner.NumberEditor(quantitySpinner, "0");

        java.text.DecimalFormat format = editor.getFormat();

        format.setDecimalFormatSymbols(
                java.text.DecimalFormatSymbols.getInstance(
                        java.util.Locale.US
                )
        );

        editor.getTextField().setLocale(java.util.Locale.US);

        quantitySpinner.setEditor(editor);

        quantitySpinner.setPreferredSize(
                new Dimension(70, 32)
        );

        editor.getTextField().setValue(1);



        
        JButton addButton = new JButton("Add to Invoice");
        styleActionButton(addButton);

        addButton.addActionListener(e -> addProductToInvoice());

        selectionPanel.add(productLabel);
        selectionPanel.add(productComboBox);
        selectionPanel.add(quantityLabel);
        selectionPanel.add(quantitySpinner);
        selectionPanel.add(addButton);

        // INVOICE TABLE
        String[] columns = {
            "Product",
            "Quantity",
            "Unit Price",
            "Subtotal"
        };

        invoiceModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        invoiceTable = new JTable(invoiceModel);

        invoiceTable.setRowHeight(28);
        invoiceTable.setFont(NORMAL_FONT);

        invoiceTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(invoiceTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BACKGROUND);

        totalLabel = new JLabel("Total: 0.00");

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        totalLabel.setForeground(PRIMARY);

        JButton completeSaleButton =
                new JButton("Complete Sale");

        styleActionButton(completeSaleButton);

        completeSaleButton.addActionListener(
                e -> completeSale()
        );

        JPanel totalPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        totalPanel.setBackground(BACKGROUND);

        totalPanel.add(totalLabel);
        totalPanel.add(completeSaleButton);

        bottomPanel.add(totalPanel, BorderLayout.EAST);

        // CENTER
        JPanel centerPanel = new JPanel(
                new BorderLayout(0, 15)
        );

        centerPanel.setBackground(BACKGROUND);

        centerPanel.add(selectionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(headingPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // LOAD PRODUCTS
    private void loadProducts() {

        productComboBox.removeAllItems();

        productComboBox.addItem(null);

        List<Product> products = productDAO.getAllProducts();

        for (Product product : products) {

            if (product.getQuantity() > 0) {
                productComboBox.addItem(product);
            }
        }

        productComboBox.setSelectedIndex(0);
    }

    // ADD PRODUCT TO INVOICE
    private void addProductToInvoice() {

        Product selectedProduct =
                (Product) productComboBox.getSelectedItem();

        if (selectedProduct == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product."
            );

            return;
        }

        int quantity = (int) quantitySpinner.getValue();

        if (quantity > selectedProduct.getQuantity()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Not enough stock available."
            );

            return;
        }

        // Check if product already exists in invoice
        for (SaleItem item : saleItems) {

            if (item.getProduct().getId()
                    == selectedProduct.getId()) {

                int newQuantity = item.getQuantity() + quantity;

                if (newQuantity > selectedProduct.getQuantity()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Not enough stock available."
                    );

                    return;
                }

                // Replace old item with updated quantity
                saleItems.remove(item);

                saleItems.add(
                        new SaleItem(selectedProduct, newQuantity)
                );

                updateInvoiceTable();
                return;
            }
        }

        saleItems.add(
                new SaleItem(selectedProduct, quantity)
        );

        updateInvoiceTable();
    }

    // UPDATE INVOICE TABLE AND TOTAL
    private void updateInvoiceTable() {

        invoiceModel.setRowCount(0);

        double total = 0;

        for (SaleItem item : saleItems) {

            double subtotal = item.getSubtotal();

            total += subtotal;

            invoiceModel.addRow(new Object[]{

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
                        subtotal
                )
            });
        }

        totalLabel.setText(
                "Total: " +
                String.format(Locale.US, "%.2f", total)
        );
    }

    // COMPLETE SALE
    private void completeSale() {

        if (saleItems.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please add products to the invoice first."
            );

            return;
        }

        // Calculate total from invoice items
        double total = 0;

        for (SaleItem item : saleItems) {
            total += item.getSubtotal();
        }

        Sale sale = new Sale(
                0,
                total,
                LocalDate.now()
        );

        boolean success = saleDAO.addSale(sale, saleItems);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Sale completed successfully!"
            );

            // Clear invoice
            saleItems.clear();

            updateInvoiceTable();

            quantitySpinner.setValue(1);

            // Reload products to get updated stock
            loadProducts();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to complete sale. Please check stock and try again.",
                    "Sale Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // BUTTON STYLE
    private void styleActionButton(JButton button) {

        button.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        button.setBackground(PRIMARY);
        button.setForeground(WHITE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setMargin(
                new java.awt.Insets(9, 15, 9, 15)
        );
    }
}
