
package model;

import java.time.LocalDate;

public class Sale {

    private int id;
    private Customer customer;
    private double total;
    private LocalDate date;

    public Sale(int id, Customer customer, double total) {
        this.id = id;
        this.customer = customer;
        this.total = total;
        this.date = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getDate() {
        return date;
    }
}
