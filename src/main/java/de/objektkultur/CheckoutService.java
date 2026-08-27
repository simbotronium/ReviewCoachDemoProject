package de.objektkultur;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class CheckoutService {

    private ProductCatalog catalog;

    public CheckoutService(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public Receipt processOrder(Order order) {
        double subtotal = 0.0;
        for (OrderLine line: order.lines()){
            Product product = catalog.findById(line.productId());
            if (product.stock() < line.quantity()) return null;
            subtotal += line.quantity()*product.price();
        }
        double discountPercent = readDiscountPercent(order.customer().status());
        double discount = subtotal * (discountPercent / 100.0);
        double subtotalAfterDiscount = subtotal - discount;
        double total = (subtotalAfterDiscount >= 50.0) ? subtotalAfterDiscount: subtotalAfterDiscount + 4.90;

        return new Receipt(order.id(), subtotal, discount, total);
    }

    private double readDiscountPercent(String customerStatus){
        try (InputStream in = getClass().getResourceAsStream("/discounts.properties")){
            Properties properties = new Properties();
            properties.load(in);
            return Double.parseDouble(properties.getProperty(customerStatus, "0"));
        } catch (IOException e){
            throw new IllegalStateException ("could not read refunds.properties", e);
        }
    }
}
