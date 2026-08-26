package de.objektkultur;

/**
 * Summary of a processed order, as it was returned to the customer at checkout.
 */
public record Receipt(String orderId, double subtotal, double discount, double total) {

}
