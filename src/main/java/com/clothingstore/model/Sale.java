
package com.clothingstore.model;

import java.time.LocalDate;
import com.clothingstore.interfaces.Printable;

public class Sale implements Printable {

    private int id;
    private double total;
    private LocalDate date;
    private String status;

    // Constructor for New Sale
    public Sale(int id, double total, LocalDate date) {

        this.id = id;
        this.total = total;
        this.date = date;
        this.status = "Completed";
    }

    // Constructor for Existing Sale
    public Sale(int id, double total, LocalDate date, String status) {

        this.id = id;
        this.total = total;
        this.date = date;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public void printDetails() {

        System.out.println("Sale ID: " + id);
        System.out.println("Total: " + total);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}
