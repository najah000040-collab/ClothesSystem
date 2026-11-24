
package com.clothingstore.model;

public class Manager extends Employee {

    public Manager(int id, String username, String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayInfo() {
        System.out.println("Manager Name: " + getName());
    }
}
