
package com.clothingstore.interfaces;

/**
 * Defines a common printing operation for classes
 * in the Clothing Store Management System.
 *
 * Any class that implements this interface must provide
 * an implementation of the printDetails() method.
 *
 * @author Najah
 */
public interface Printable {

    /**
     * Prints the details of an object.
     *
     * Implementing classes provide their own implementation
     * of this method.
     */
    void printDetails();

}
