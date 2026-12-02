
package com.clothingstore.model;

import java.time.LocalDate;
import com.clothingstore.interfaces.Printable;

/**
 * Represents a sales transaction in the Clothing Store
 * Management System.
 *
 * Stores the sale ID, total amount, sale date, and status.
 * Implements the Printable interface to display sale details.
 *
 * @author Najah
 */
public class Sale implements Printable {

    private int id;
    private double total;
    private LocalDate date;
    private String status;

    /**
     * Constructs a new sale with the specified information.
     *
     * The status of a new sale is set to "Completed" by default.
     *
     * @param id the sale's unique ID
     * @param total the total sale amount
     * @param date the date of the sale
     */
    public Sale(int id, double total, LocalDate date) {

        this.id = id;
        this.total = total;
        this.date = date;
        this.status = "Completed";
    }

    /**
     * Constructs an existing sale with its stored status.
     *
     * @param id the sale's unique ID
     * @param total the total sale amount
     * @param date the date of the sale
     * @param status the current status of the sale
     */
    public Sale(int id, double total, LocalDate date, String status) {

        this.id = id;
        this.total = total;
        this.date = date;
        this.status = status;
    }

    /**
     * Returns the sale ID.
     *
     * @return the sale ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the total sale amount.
     *
     * @return the total amount
     */
    public double getTotal() {
        return total;
    }

    /**
     * Returns the sale date.
     *
     * @return the sale date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the current sale status.
     *
     * @return the sale status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Updates the sale status.
     *
     * @param status the new sale status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Prints the details of the sale.
     *
     * Displays the sale ID, total amount, date, and status.
     */
    @Override
    public void printDetails() {

        System.out.println("Sale ID: " + id);
        System.out.println("Total: " + total);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}
