package de.objektkultur;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple in memory store of all orders that have been completed so far.
 */
public class OrderStore {

    private final Map<String, PlacedOrder> ordersById = new HashMap<>();

    public OrderStore(List<PlacedOrder> orders) {
        for (PlacedOrder order : orders) {
            ordersById.put(order.orderId(), order);
        }
    }

    /**
     * Looks up a placed order by its id.
     */
    public PlacedOrder findByOrderId(String orderId) {
        return ordersById.get(orderId);
    }

    public static OrderStore withSampleData() {
        return new OrderStore(List.of(
                new PlacedOrder("O-1001", new Customer("C-1", "Anna Berger", "PREMIUM"),
                        new Receipt("O-1001", 120.00, 12.00, 108.00)),
                new PlacedOrder("O-1002", new Customer("C-2", "Jonas Klein", "STANDARD"),
                        new Receipt("O-1002", 45.50, 0.00, 50.40)),
                new PlacedOrder("O-1003", new Customer("C-3", "Mara Voigt", "PREMIUM"),
                        new Receipt("O-1003", 210.00, 21.00, 189.00))
        ));
    }
}
