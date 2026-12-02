
package com.clothingstore.model;

/**
 * Represents an employee in the Clothing Store Management System.
 *
 * The Employee class inherits common user information from the
 * User class and adds the employee's name.
 *

 */


public class Employee extends User {

    private String name;

    
     /**
     * Constructs a new Employee with the specified information.
     *
     * @param id the employee's unique ID
     * @param username the employee's login username
     * @param password the employee's password
     * @param name the employee's name
     */
    
    public Employee(int id, String username, String password, String name) {
        super(id, username, password);
        this.name = name;
    }
    
     /**
     * Returns the employee's name.
     *
     * @return the employee's name
     */
    public String getName() {
        return name;
    }

     /**
     * Displays the employee's information.
     */
    
    @Override
    public void displayInfo() {
        System.out.println("Employee Name: " + name);
    }
}
