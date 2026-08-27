package de.objektkultur;

import java.util.Properties;

/**
 * TODO implement this class as part of the assignment.
 * See the task description for the exact requirements.
 */
public class RefundService {
    OrderStore orderStore;

    public RefundService(OrderStore orderStore) {
        this.orderStore = orderStore;
    }

    public RefundConfirmation processRefund(String orderId, String reason) {

        try {
            PlacedOrder order = orderStore.findByOrderId(orderId);
            double total = order.receipt().total();
            if (reason.equals("DEFECT")) {
                return new RefundConfirmation(orderId, total, 0, total);
            }
            double fee = 0;
            Properties appProps = new Properties();
            appProps.load(getClass().getClassLoader().getResourceAsStream("discounts.properties"));
            fee = Double.parseDouble(appProps.getProperty(order.customer().status()));
            double netTotal = 0;
            if (total >= 100 && fee > 10) {
                fee = 10;
                netTotal = 10;
            } else {
                netTotal = total - ((total / 100) * fee);
            }

            return new RefundConfirmation(orderId, total, fee, netTotal);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
