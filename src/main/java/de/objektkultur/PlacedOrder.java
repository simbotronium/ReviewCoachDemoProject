package de.objektkultur;

/**
 * A previously completed order together with the customer who placed it
 * and the receipt that was issued at checkout.
 */
public record PlacedOrder(String orderId, Customer customer, Receipt receipt) {

}
