/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: VipEmailTemplate.java
 * Description: Concrete email template for VIP customer segment.
 */

package edu.bu.met.cs665.hw3;

/**
 * Concrete email template for VIP customers. Implements premium,
 * exclusive messaging befitting our highest-tier customer relationship.
 */
public class VipEmailTemplate extends EmailTemplate {

  /**
   * Constructs a VipEmailTemplate for the given customer.
   */
  public VipEmailTemplate(Customer customer) {
    super(customer);
  }

  /**
   * Primitive operation — distinguished greeting reflecting VIP status.
   */
  @Override
  public String getGreeting() {
    return "Dear Valued VIP Member " + customer.getName() + ",";
  }

  /**
   * Primitive operation — body emphasizing exclusivity and premium service.
   */
  @Override
  public String getBody() {
    return "As one of our most esteemed VIP members, we are pleased to "
        + "present you with an exclusive preview of our latest premium "
        + "offerings and personalized services curated especially for you.";
  }

  /**
   * Hook override — VIP customers receive a more distinguished sign-off.
   */
  @Override
  public String hook() {
    return "Warmest regards,\nYour Dedicated VIP Concierge Team";
  }
}