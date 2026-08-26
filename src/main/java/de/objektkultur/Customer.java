package de.objektkultur;

/**
 * Represents a customer placing an order.
 * The status is either "STANDARD" or "PREMIUM" and determines fees and
 * discounts applied throughout the shop.
 */
public record Customer(String id, String name, String status) {

}
