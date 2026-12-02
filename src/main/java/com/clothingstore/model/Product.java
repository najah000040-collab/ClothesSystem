
package com.clothingstore.model;

/**
 * Represents a product in the Clothing Store Management System.
 *
 * Stores the product's ID, name, price, and available quantity.
 * @author Najah
 */


public class Product {

    private int id;
    private String name;
    private double price;
    private int quantity;
    
    
    /**
     * Constructs a new Product with the specified information.
     *
     * @param id the product's unique ID
     * @param name the product's name
     * @param price the product's price
     * @param quantity the available product quantity
     */

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
      /**
     * Returns the product's ID.
     *
     * @return the product ID
     */

    public int getId() {
        return id;
    }
    
     /**
     * Returns the product's name.
     *
     * @return the product name
     */

    public String getName() {
        return name;
    }
    
     /**
     * Returns the product's price.
     *
     * @return the product price
     */

    public double getPrice() {
        return price;
    }
    
     /**
     * Returns the available quantity of the product.
     *
     * @return the product quantity
     */

    public int getQuantity() {
        return quantity;
    }
    
    /**
     * Returns the product name as its string representation.
     *
     * @return the product name
     */

    @Override
    public String toString() {
        return name;
    }
}
