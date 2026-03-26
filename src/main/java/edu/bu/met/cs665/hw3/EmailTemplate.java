/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: EmailTemplate.java
 * Description: Abstract base class defining the template method for email generation.
 */

package edu.bu.met.cs665.hw3;

/**
 * Abstract base class for the email generation system, implementing the
 * Template Method pattern. Defines the skeleton of the email generation
 * algorithm while deferring customer-specific content to subclasses.
 */
public abstract class EmailTemplate {

  protected Customer customer;

  /**
   * Constructs an EmailTemplate for the given customer.
   */
  public EmailTemplate(Customer customer) {
    this.customer = customer;
  }

  /**
   * Template method — defines the fixed structure of the email.
   * Cannot be overridden by subclasses.
   */
  public final String generateEmail() {
    return getGreeting() + "\n\n" + getBody() + "\n\n" + hook();
  }

  /**
   * Primitive operation — the opening greeting, specific to each customer segment.
   */
  public abstract String getGreeting();

  /**
   * Primitive operation — the main body content, specific to each customer segment.
   */
  public abstract String getBody();

  /**
   * Hook operation — a default closing that subclasses may override if needed.
   */
  public String hook() {
    return "Best regards,\nThe Customer Relations Team";
  }
}