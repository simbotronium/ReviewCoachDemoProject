package de.objektkultur;

import java.util.ArrayList;
import java.util.List;

/**
 * for testing purposes only
 */
public class Main {
    public static void main(String[] args) {

        try {
            CheckoutService cs = new CheckoutService(ProductCatalog.withSampleData());
            Customer customer = new Customer("simon", "Simon Jäckel", "PREMIUM");
            List<OrderLine> lines = new ArrayList<>();
            lines.add(new OrderLine("P-1", 10));
            lines.add(new OrderLine("P-2", 10));
            Order order = new Order("simonsOrder", customer, lines);
            System.out.println(cs.processOrder(order));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}