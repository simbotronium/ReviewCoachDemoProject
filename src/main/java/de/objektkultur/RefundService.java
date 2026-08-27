package de.objektkultur;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class RefundService {

    private OrderStore orderStore;

    public RefundService(OrderStore orderStore) {
        this.orderStore = orderStore;
    }

    public RefundConfirmation processRefund(String orderId, String reason) {
        PlacedOrder placedOrder = orderStore.findByOrderId(orderId);

        double refundAmount = placedOrder.receipt().total();
        double fee = 0.0;

        if(!reason.equals("DEFECT")) {
            double feePercent = readFeePercent(placedOrder.customer().status());
            fee = refundAmount * (feePercent/100.0);

            if (refundAmount >= 100.0 && fee > 10.0){
                fee = 10.0;
            }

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
