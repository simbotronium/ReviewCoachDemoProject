package de.objektkultur;

import java.util.List;

/**
 * An order placed by a customer, consisting of one or more order lines.
 */
public record Order(String id, Customer customer, List<OrderLine> lines) {

}
