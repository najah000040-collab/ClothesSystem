
package model;

import java.time.LocalDate;
import com.clothingstore.interfaces.Printable;

public class Sale implements Printable {

    private int id;
    private Customer customer;
    private double total;
    private LocalDate date;

    public Sale(int id, Customer customer, double total, LocalDate toLocalDate) {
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
    
    @Override
public void printDetails() {
    System.out.println("Sale ID: " + id);
    System.out.println("Customer: " + customer.getName());
    System.out.println("Total: " + total);
    System.out.println("Date: " + date);
}
}
