
package com.clothingstore.model;

/**
 * Represents an individual item within a sales transaction.
 *
 * Stores the product and its quantity.
 * Calculates the subtotal based on the product price and quantity.
 *
 * @author Najah

 */
public class SaleItem {

    private Product product;
    private int quantity;

    /**
     * Constructs a new SaleItem with the specified product and quantity.
     *
     * @param product the product included in the sale
     * @param quantity the quantity of the product
     */
    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Returns the product associated with this sale item.
     *
     * @return the product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Returns the quantity of the product.
     *
     * @return the product quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the subtotal for this sale item.
     *
     * The subtotal is calculated by multiplying the product price
     * by the quantity.
     *
     * @return the subtotal amount
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
