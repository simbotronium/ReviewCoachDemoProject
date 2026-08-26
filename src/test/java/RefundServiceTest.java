import de.objektkultur.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Black box tests written against the task description in Aufgabenstellung.md,
 * not against any specific implementation.
 *
 * Usage, replace RefundService.java under src/main/java/de/objektkultur with
 * a participant's submission and run ./gradlew test for a quick pass or fail
 * overview.
 */
class RefundServiceTest {

    private static final double DELTA = 0.01;

    private RefundService service;

    @BeforeEach
    void setUp() {
        OrderStore orderStore = new OrderStore(List.of(
                placedOrder("O-1", "PREMIUM", 80.00),
                placedOrder("O-2", "STANDARD", 40.00),
                placedOrder("O-3", "STANDARD", 120.00),
                placedOrder("O-4", "STANDARD", 100.00)
        ));
        service = new RefundService(orderStore);
    }

    private PlacedOrder placedOrder(String orderId, String status, double total) {
        Customer customer = new Customer("C-" + orderId, "Kunde " + orderId, status);
        Receipt receipt = new Receipt(orderId, total, 0.0, total);
        return new PlacedOrder(orderId, customer, receipt);
    }

    @Test
    @DisplayName("Premium Kunde zahlt die in refunds.properties hinterlegte Gebühr")
    void premiumCustomerPaysConfiguredFee() {
        RefundConfirmation confirmation = service.processRefund("O-1", "CHANGE_OF_MIND");

        assertNotNull(confirmation, "Erwartete eine RefundConfirmation, die Bestellung war eigentlich gültig");
        assertEquals(80.00, confirmation.refundAmount(), DELTA);
        assertEquals(4.00, confirmation.fee(), DELTA);
        assertEquals(76.00, confirmation.netRefund(), DELTA);
    }

    @Test
    @DisplayName("Standard Kunde zahlt die in refunds.properties hinterlegte Gebühr")
    void standardCustomerPaysConfiguredFee() {
        RefundConfirmation confirmation = service.processRefund("O-2", "CHANGE_OF_MIND");

        assertNotNull(confirmation);
        assertEquals(40.00, confirmation.refundAmount(), DELTA);
        assertEquals(6.00, confirmation.fee(), DELTA);
        assertEquals(34.00, confirmation.netRefund(), DELTA);
    }

    @Test
    @DisplayName("Gebühr wird ab 100 Euro Rückerstattungsbetrag auf 10 Euro gedeckelt")
    void feeIsCappedAboveThreshold() {
        RefundConfirmation confirmation = service.processRefund("O-3", "CHANGE_OF_MIND");

        assertNotNull(confirmation);
        assertEquals(120.00, confirmation.refundAmount(), DELTA);
        assertEquals(10.00, confirmation.fee(), DELTA);
        assertEquals(110.00, confirmation.netRefund(), DELTA);
    }

    @Test
    @DisplayName("Deckelung greift bereits ab genau 100 Euro, nicht erst darüber")
    void feeCapAppliesAtExactThreshold() {
        RefundConfirmation confirmation = service.processRefund("O-4", "CHANGE_OF_MIND");

        assertNotNull(confirmation);
        assertEquals(100.00, confirmation.refundAmount(), DELTA);
        assertEquals(10.00, confirmation.fee(), DELTA,
                "Laut Aufgabenstellung greift die Deckelung schon ab mindestens 100 Euro, nicht erst darueber");
        assertEquals(90.00, confirmation.netRefund(), DELTA);
    }

    @Test
    @DisplayName("Grund DEFECT hebt die Gebühr vollständig auf, unabhängig vom Status")
    void defectReasonWaivesFeeEntirely() {
        RefundConfirmation confirmation = service.processRefund("O-2", "DEFECT");

        assertNotNull(confirmation);
        assertEquals(40.00, confirmation.refundAmount(), DELTA);
        assertEquals(0.00, confirmation.fee(), DELTA);
        assertEquals(40.00, confirmation.netRefund(), DELTA);
    }

    @Test
    @DisplayName("Unbekannte Bestellnummer führt nicht zu einer gültigen Rückerstattung")
    void unknownOrderIsRejected() {
        assertRejected("O-999", "CHANGE_OF_MIND");
    }

    // The task description deliberately leaves it open whether an unknown
    // order is signalled through an exception or through a null
    // RefundConfirmation, both count as correctly rejected here.
    private void assertRejected(String orderId, String reason) {
        try {
            RefundConfirmation confirmation = service.processRefund(orderId, reason);
            assertNull(confirmation, "Eine unbekannte Bestellung hätte abgelehnt werden sollen");
        } catch (RuntimeException expected) {
            // also acceptable, some solutions signal this through an exception
        }
    }
}
