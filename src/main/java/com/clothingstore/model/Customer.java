
package com.clothingstore.model;


/**
 * Represents a customer in the Clothing Store Management System.
 *
 * Stores the customer's ID, name, and phone number.
 *
 * @author Najah

 */

public class Customer {

    private int id;
    private String name;
    private String phone;

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
