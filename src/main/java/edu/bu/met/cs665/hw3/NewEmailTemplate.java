/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: NewEmailTemplate.java
 * Description: Concrete email template for New customer segment.
 */

package edu.bu.met.cs665.hw3;

/**
 * Concrete email template for New customers. Implements a welcoming,
 * introductory message designed to orient them to our services.
 */
public class NewEmailTemplate extends EmailTemplate {

  /**
   * Constructs a NewEmailTemplate for the given customer.
   */
  public NewEmailTemplate(Customer customer) {
    super(customer);
  }

  /**
   * Primitive operation — welcoming greeting for a first-time customer.
   */
  @Override
  public String getGreeting() {
    return "Welcome, " + customer.getName() + "!";
  }

  /**
   * Primitive operation — body introducing the company and its offerings.
   */
  @Override
  public String getBody() {
    return "We are thrilled to have you on board. As a new customer, we "
        + "want to make sure you get the most out of our services. Please "
        + "don't hesitate to reach out if you need any assistance getting started.";
  }
}