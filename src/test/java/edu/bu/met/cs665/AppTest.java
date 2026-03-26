/**
 * Name: Issam Alaga
 * Course: CS665 Software Designs & Patterns
 * Date: 03/26/2026
 * File Name: AppTest.java
 * Description: Unit tests verifying the email generation behavior for each customer segment.
 */
package edu.bu.met.cs665.hw3;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit tests for the email generation system, verifying that each customer
 * segment produces the correct greeting, body, and closing content.
 */
public class AppTest {

    public AppTest() {
    }

    @Test
    public void testBusinessEmailGreeting() {
        Customer customer = new Customer("John Smith", "john@company.com");
        BusinessEmailTemplate template = new BusinessEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Dear John Smith"));
    }

    @Test
    public void testReturningEmailGreeting() {
        Customer customer = new Customer("Jane Doe", "jane@email.com");
        ReturningEmailTemplate template = new ReturningEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Welcome back, Jane Doe"));
    }

    @Test
    public void testFrequentEmailGreeting() {
        Customer customer = new Customer("Bob Johnson", "bob@email.com");
        FrequentEmailTemplate template = new FrequentEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Dear Loyal Customer Bob Johnson"));
    }

    @Test
    public void testNewEmailGreeting() {
        Customer customer = new Customer("Alice Brown", "alice@email.com");
        NewEmailTemplate template = new NewEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Welcome, Alice Brown"));
    }

    @Test
    public void testVipEmailGreeting() {
        Customer customer = new Customer("James Wilson", "james@email.com");
        VipEmailTemplate template = new VipEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Dear Valued VIP Member James Wilson"));
    }

    @Test
    public void testVipHookOverride() {
        Customer customer = new Customer("James Wilson", "james@email.com");
        VipEmailTemplate template = new VipEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("VIP Concierge Team"));
    }

    @Test
    public void testDefaultHook() {
        Customer customer = new Customer("Alice Brown", "alice@email.com");
        NewEmailTemplate template = new NewEmailTemplate(customer);

        assertTrue(template.generateEmail().contains("Customer Relations Team"));
    }
}