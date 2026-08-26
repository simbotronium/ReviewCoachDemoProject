package de.objektkultur;

/**
 * Represents a product that can be purchased in the shop.
 */
public record Product(String id, String name, double price, int stock) {

}
