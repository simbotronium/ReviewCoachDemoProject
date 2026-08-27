package de.objektkultur;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class RefundService {

    private static final double NO_FEE = 0.0;
    private static final double PERCENT_DIVISOR = 100.0;
    private static final double FEE_CAP_THRESHOLD = 100.0;
    private static final double MAX_FEE = 10.0;
    private static final String DEFECT_REASON = "DEFECT";

    private final OrderStore orderStore;
    private final Properties refundFees = new Properties();

    public RefundService(OrderStore orderStore) {
        this.orderStore = orderStore;

        try (InputStream input = getClass().getClassLoader().getResourceAsStream("refunds.properties")) {
            if (input == null) {
                throw new IllegalStateException("Could not load refunds.properties");
            }
            refundFees.load(input);
        } catch (IOException e) {
            throw new UncheckedIOException("Error while loading refunds.properties", e);
        }
    }

    public RefundConfirmation processRefund(String orderId, String reason) {
        PlacedOrder placedOrder = orderStore.findByOrderId(orderId);
        if (placedOrder == null) {
            throw new IllegalArgumentException("Unknown order id: " + orderId);
        }

        double refundAmount = placedOrder.receipt().total();
        double fee = NO_FEE;

        if (!DEFECT_REASON.equals(reason)) {
            String customerStatus = placedOrder.customer().status();
            String feeString = refundFees.getProperty(customerStatus);

            if (feeString == null) {
                throw new IllegalStateException("Missing refund fee for customer status: " + customerStatus);
            }

            try {
                double feePercent = Double.parseDouble(feeString);
                fee = refundAmount * feePercent / PERCENT_DIVISOR;
            } catch (NumberFormatException e) {
                throw new IllegalStateException("Invalid refund fee for customer status: " + customerStatus, e);
            }

            if (refundAmount >= FEE_CAP_THRESHOLD && fee > MAX_FEE) {
                fee = MAX_FEE;
            }
        }

        double netRefund = refundAmount - fee;

        return new RefundConfirmation(orderId, refundAmount, fee, netRefund);
    }
}