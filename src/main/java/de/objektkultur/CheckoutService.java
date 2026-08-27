package de.objektkultur;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class CheckoutService {

    private final ProductCatalog catalog;

    public CheckoutService(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public Receipt processOrder(Order order) {
        // TODO implement according to the task description
        double subtotal = 0.0;

        for (OrderLine line:order.lines()) {
            Product product = catalog.findById(line.productId());
            if(product.stock()<line.quantity()) continue;
            subtotal += line.quantity()*product.price();
        }

        double subtotalAfterDiscount = subtotal;
        double discount = 0.0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(getClass().getResource("/discounts.properties").toURI())));
            br.readLine();
            br.readLine();

            if (order.customer().status().equals("PREMIUM")) {
                double discountPercent = Double.parseDouble(br.readLine().split("=")[1]);
                discount = subtotal * (discountPercent / 100.0);
                subtotalAfterDiscount = subtotal - discount;
            }

            double total = (subtotalAfterDiscount < 50.0) ? subtotalAfterDiscount + 4.9 : subtotalAfterDiscount;

            return new Receipt(order.id(), subtotal, discount, total);
        }

        catch(Exception e) {
            e.printStackTrace();
            return null;
        }

    }
}
