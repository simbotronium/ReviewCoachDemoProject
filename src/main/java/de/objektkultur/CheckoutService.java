package de.objektkultur;

import java.util.List;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class CheckoutService {
    ProductCatalog catalog;

    public CheckoutService(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public Receipt processOrder(Order order) {
        try {
            List<OrderLine> orders = order.lines();
            Receipt receipt;
            double subtotal = 0.0;
            double discount = 0.0;
            double total = 0.0;

            for (int i = 0; i < orders.size(); i++) {
                OrderLine line = orders.get(i);
                Product product = catalog.findById(line.productId());

                if (product.stock() < 1) {
                    return null;
                }

                subtotal += product.price();
            }

            Properties appProps = new Properties();
            appProps.load(getClass().getClassLoader().getResourceAsStream("discounts.properties"));
            double discountRate = Double.parseDouble(appProps.getProperty(order.customer().status()));

            discount = (subtotal / 100) * discountRate;
            total = subtotal - discount;

            if (total < 50) {
                total += 4.9;
            }

            receipt = new Receipt(order.id(), subtotal, discount, total);
            return receipt;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
