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
    private final Properties refundProperties = new Properties();

    public static final int GROSS_REFUND_THRESHOLD = 100;
    public static final int MAX_FEE = 10;

    public RefundService(OrderStore orderStore) {
        this.orderStore = orderStore;
        loadProperties();
    }

    public RefundConfirmation processRefund(String orderId, String reason) {
        PlacedOrder originalOrder = orderStore.findByOrderId(orderId);
        if (originalOrder == null) {
            return null;
        }

        double grossRefundAmount = originalOrder.receipt().total();
        double fee = 0.0;

        // Gebühr entfällt vollständig bei Grund "DEFECT"
        if (!"DEFECT".equalsIgnoreCase(reason)) {
            String customerStatus = originalOrder.customer().status();
            String rateString = refundProperties.getProperty(customerStatus, "0.0");
            double feePercentage = Double.parseDouble(rateString);

            // Reguläre Prozentgebühr berechnen
            fee = grossRefundAmount * (feePercentage / 100.0);

            // Deckelung auf max. 10 Euro, wenn der Betrag vor Abzug >= 100 Euro ist
            if (grossRefundAmount >= GROSS_REFUND_THRESHOLD && fee > MAX_FEE) {
                fee = MAX_FEE;
            }
        }

        double netRefundAmount = grossRefundAmount - fee;

        return new RefundConfirmation(
                orderId,
                grossRefundAmount,
                fee,
                netRefundAmount
        );
    }

    private void loadProperties() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("refunds.properties")) {
            if (input != null) {
                refundProperties.load(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
