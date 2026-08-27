package de.objektkultur;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class CheckoutService {

    private final ProductCatalog productCatalog;
    private final Map<String, Integer> discountCatalog; // Value: Discount in Percent

    public CheckoutService(ProductCatalog catalog) {
        this.productCatalog = catalog.withSampleData();
        this.discountCatalog = loadDiscounts("discounts.properties");
    }

    private Map<String, Integer> loadDiscounts(String filePath) {
        Map<String, Integer> discounts = new HashMap<>();

        try (var in = getClass().getClassLoader().getResourceAsStream(filePath);
             var lines = new BufferedReader(new InputStreamReader(in)).lines()) {
            lines.filter(line -> line.contains("="))
                    .map(line -> line.split("=", 2))
                    .forEach(parts -> discounts.put(
                            parts[0].trim(),
                            Integer.parseInt(parts[1].trim())
                    ));
        } catch (IOException e) {
            throw new RuntimeException("Error when loading discounts from file: " + filePath, e);
        }
        System.out.println(discounts);
        return discounts;
    }

    public Receipt processOrder(Order order) {

        double subtotal = 0;

        // Go through all order lines, fetch product and calc price
        for(OrderLine line : order.lines()) {
            Product product = productCatalog.findById(line.productId());

            if(product != null) {

                // does quantity exceed stock?
                boolean quantityExceedsStock = product.stock() < line.quantity();
                if(quantityExceedsStock) return null;

                // calculate price for quantity of product
                double priceForProduct = line.quantity() * product.price();
                subtotal += priceForProduct;

            } else {
                // product not found -> not a valid order
                return null;
            }
        }

        // Calculate a possible discount
        String customerStatus = order.customer().status();
        Integer discount = discountCatalog.get(customerStatus);
        if(discount == null) {
            // No discount found for customer --> Invalid order?
            return null;
        }

        double total = subtotal * (1.0 - (discount / 100.0));

        return new Receipt(
                order.id(),
                subtotal,
                discount,
                total);
    }

}
