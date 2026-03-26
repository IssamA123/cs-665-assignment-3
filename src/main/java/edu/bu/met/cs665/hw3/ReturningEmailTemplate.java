/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: ReturningEmailTemplate.java
 * Description: Concrete email template for Returning customer segment.
 */

package edu.bu.met.cs665.hw3;

/**
 * Concrete email template for Returning customers. Implements warm,
 * appreciation-focused messaging that acknowledges their continued loyalty.
 */
public class ReturningEmailTemplate extends EmailTemplate {

  /**
   * Constructs a ReturningEmailTemplate for the given customer.
   */
  public ReturningEmailTemplate(Customer customer) {
    super(customer);
  }

  /**
   * Primitive operation — warm greeting acknowledging the customer's return.
   */
  @Override
  public String getGreeting() {
    return "Welcome back, " + customer.getName() + "!";
  }

  /**
   * Primitive operation — body focused on appreciation and new offerings.
   */
  @Override
  public String getBody() {
    return "It's great to have you back. As a returning customer, we wanted "
        + "to share our latest offerings and exclusive deals we have put "
        + "together with you in mind.";
  }
}