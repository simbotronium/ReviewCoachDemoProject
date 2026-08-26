package de.objektkultur;

/**
 * Represents a customer placing an order.
 * The status is either "STANDARD" or "PREMIUM" and determines the discount rate
 * that is applied at checkout.
 */
public record Customer(String id, String name, String status) {

}
