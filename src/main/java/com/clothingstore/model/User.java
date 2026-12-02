
package com.clothingstore.model;


/**
 * Represents the base class for all users in the Clothing Store
 * Management System.
 *
 * This is an abstract class that stores common user information
 * such as ID, username, and password.
 *
 * Other user classes inherit from this class.
 *
 */



public abstract class User {

    private int id;
    private String username;
    private String password;

    
    /**
     * Constructs a new User with the specified information.
     *
     * @param id the user's unique ID
     * @param username the user's login username
     * @param password the user's password
     */
    
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    
    }
    
    
      /**
     * Returns the user's ID.
     *
     * @return the user ID
     */

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
    
    
    /**
     * Returns the user's password.
     *
     * @return the password
     */

    public String getPassword() {
        return password;
    }
    
    

    public abstract void displayInfo();
}
