/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: BusinessEmailTemplate.java
 * Description: Concrete email template for Business customer segment.
 */

package edu.bu.met.cs665.hw3;

/**
 * Concrete email template for Business customers. Implements formal,
 * partnership-focused messaging appropriate for a business relationship.
 */
public class BusinessEmailTemplate extends EmailTemplate {

  /**
   * Constructs a BusinessEmailTemplate for the given customer.
   */
  public BusinessEmailTemplate(Customer customer) {
    super(customer);
  }

  /**
   * Primitive operation — formal greeting for a business customer.
   */
  @Override
  public String getGreeting() {
    return "Dear " + customer.getName() + ",";
  }

  /**
   * Primitive operation — professional body emphasizing partnership value.
   */
  @Override
  public String getBody() {
    return "As a valued business partner, we would like to inform you of "
        + "our latest enterprise solutions and partnership opportunities "
        + "tailored specifically for your organization.";
  }
}