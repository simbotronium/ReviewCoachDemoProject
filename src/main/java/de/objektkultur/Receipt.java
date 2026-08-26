package de.objektkultur;

/**
 * Summary of a processed order, returned to the caller after checkout.
 */
public record Receipt(String orderId, double subtotal, double discount, double total) {

    @Override
    public String toString() {
        return "Receipt for order " + orderId
                + ", subtotal=" + subtotal
                + ", discount=" + discount
                + ", total=" + total;
    }

}
