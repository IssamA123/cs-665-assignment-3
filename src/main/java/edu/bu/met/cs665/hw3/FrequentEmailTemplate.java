/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: FrequentEmailTemplate.java
 * Description: Concrete email template for Frequent customer segment.
 */

package edu.bu.met.cs665.hw3;

/**
 * Concrete email template for Frequent customers. Implements messaging
 * that recognizes their ongoing engagement and rewards their loyalty.
 */
public class FrequentEmailTemplate extends EmailTemplate {

  /**
   * Constructs a FrequentEmailTemplate for the given customer.
   */
  public FrequentEmailTemplate(Customer customer) {
    super(customer);
  }

  /**
   * Primitive operation — greeting that recognizes the customer's loyalty.
   */
  @Override
  public String getGreeting() {
    return "Dear Loyal Customer " + customer.getName() + ",";
  }

  /**
   * Primitive operation — body highlighting rewards and exclusive benefits.
   */
  @Override
  public String getBody() {
    return "Your continued support means the world to us. As one of our "
        + "most frequent customers, we have put together an exclusive rewards "
        + "package and special offers available only to you.";
  }
}