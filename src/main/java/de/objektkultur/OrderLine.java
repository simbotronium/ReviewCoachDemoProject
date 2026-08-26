package de.objektkultur;

/**
 * A single line item within an order, referencing a product by its id.
 */
public record OrderLine(String productId, int quantity) {

}
