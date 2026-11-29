
package com.clothingstore.model;

import java.time.LocalDate;
import com.clothingstore.interfaces.Printable;

public class Sale implements Printable {

    private int id;
    private double total;
    private LocalDate date;

    public Sale(int id, double total, LocalDate date) {
        this.id = id;
        this.total = total;
        this.date = date;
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

    @Override
    public void printDetails() {
        System.out.println("Sale ID: " + id);
        System.out.println("Total: " + total);
        System.out.println("Date: " + date);
    }
}
