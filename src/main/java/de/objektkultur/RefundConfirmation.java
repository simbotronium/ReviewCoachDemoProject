package de.objektkultur;

/**
 * Summary of a processed refund, returned to the caller.
 */
public record RefundConfirmation(String orderId, double refundAmount, double fee, double netRefund) {

}
