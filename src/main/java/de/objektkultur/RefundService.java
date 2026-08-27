package de.objektkultur;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class RefundService {

    private final OrderStore orderStore;
    private final String DEFECT_REASON = "DEFECT";
    private final double HIGH_VALUE_THRESHOLD = 100.0;
    private final double CAPPED_FEE = 10.0;

    public RefundService(OrderStore orderStore) {
        // TODO store whatever this class needs to do its job
        this.orderStore = orderStore;
    }

    public RefundConfirmation processRefund(String orderId, String reason) {
        // TODO implement according to the task description
        PlacedOrder placedOrder = orderStore.findByOrderId(orderId);
        if (placedOrder == null) return null;
        double refundAmount = placedOrder.receipt().total();
        double fee = 0.0;
        if (!reason.equals(DEFECT_REASON)) {
            double feePercent = readFeePercent(placedOrder.customer().status());
            fee = refundAmount * feePercent / 100.0;
            if (refundAmount >= HIGH_VALUE_THRESHOLD || fee > CAPPED_FEE) fee = CAPPED_FEE;
        }
        double netRefund = refundAmount - fee;
        return new RefundConfirmation(orderId, refundAmount, fee, netRefund);
    }

    private double readFeePercent(String customerStatus) {
        try (InputStream in = getClass().getResourceAsStream("/refunds.properties")) {
            Properties properties = new Properties();
            properties.load(in);
            return Double.parseDouble(properties.getProperty(customerStatus, "0"));
        } catch (IOException e) {
            throw new IllegalStateException("could not read refunds.properties", e);
        }
    }
}