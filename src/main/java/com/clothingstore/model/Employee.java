
package com.clothingstore.model;

public class Employee extends User {

    private String name;

    public Employee(int id, String username, String password, String name) {
        super(id, username, password);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void displayInfo() {
        System.out.println("Employee Name: " + name);
    }
}
