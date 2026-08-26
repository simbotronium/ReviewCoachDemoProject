package de.objektkultur;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple in memory catalog of all products available in the shop.
 */
public class ProductCatalog {

    private final Map<String, Product> productsById = new HashMap<>();

    public ProductCatalog(List<Product> products) {
        for (Product product : products) {
            productsById.put(product.id(), product);
        }
    }

    /**
     * Looks up a product by its id.
     * Returns null if no product with the given id exists in the catalog.
     */
    public Product findById(String productId) {
        return productsById.get(productId);
    }

    public static ProductCatalog withSampleData() {
        return new ProductCatalog(List.of(
                new Product("P-1", "Wireless Mouse", 24.90, 42),
                new Product("P-2", "Mechanical Keyboard", 89.00, 17),
                new Product("P-3", "USB-C Hub", 39.50, 8),
                new Product("P-4", "Monitor Stand", 54.00, 0),
                new Product("P-5", "Webcam HD", 45.75, 23)
        ));
    }
}
