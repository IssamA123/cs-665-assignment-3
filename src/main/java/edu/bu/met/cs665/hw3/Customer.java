/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: Customer.java
 * Description: Represents a customer data object used by the email generation system.
 */

package edu.bu.met.cs665.hw3;

/**
 * Represents a customer in the email generation system.
 * A plain data class — holds identity information only, no email behavior.
 */
public class Customer {

  private String name;
  private String email;

  /**
   * Constructs a Customer with the given name and email address.
   */
  public Customer(String name, String email) {
    this.name = name;
    this.email = email;
  }

  /**
   * Returns the customer's name.
   */
  public String getName() {
    return name;
  }

  /**
   * Returns the customer's email address.
   */
  public String getEmail() {
    return email;
  }
}