package de.objektkultur;

import java.io.InputStream;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class CheckoutService {

    private ProductCatalog catalog;
    private Properties discounts = new Properties();

    public CheckoutService(ProductCatalog catalog) {
        try {
            this.catalog = catalog;
            InputStream input = getClass().getClassLoader().getResourceAsStream("discounts.properties");
            discounts.load(input);
        } catch (Exception e) {}
    }

    public Receipt processOrder(Order order) {
        if (order == null) {
            return null;
        }

        double subtotal = 0.0;

        for (OrderLine line : order.lines()) {
            Product product = catalog.findById(line.productId());

            if (product == null || line.quantity() > product.stock()) {
                return null;
            }

            subtotal += product.price() * line.quantity();
        }

        double discountPercent = Double.parseDouble(discounts.getProperty(order.customer().status()));
        double discountModifier = 1 - (discountPercent / 100);
        double total = subtotal * discountModifier;
        double discount = subtotal - total;

        if (total < 50.0) {
            total += 4.90;
        }

        return new Receipt(order.id(), subtotal, discount, total);
    }
}
