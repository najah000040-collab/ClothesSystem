
package com.clothingstore.model;


   /**
     * Represents a manager in the clothing store system.
   */

  
public class Manager extends Employee {
    
     /**
     * Creates a new manager.
     *
     * @param id the manager's unique ID
     * @param username the manager's login username
     * @param password the manager's password
     * @param name the manager's name
     */
    

    public Manager(int id, String username, String password, String name) {
        super(id, username, password, name);
    }
    
     /**
     * Displays the manager's information.
     *
     * Overrides the displayInfo method inherited from Employee.
     */

    @Override
    public void displayInfo() {
        System.out.println("Manager Name: " + getName());
    }
}
