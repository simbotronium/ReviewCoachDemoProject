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
 * Usage, replace CheckoutService.java under src/main/java/de/objektkultur with
 * a participant's submission and run ./gradlew test for a quick pass or fail
 * overview.
 */
class CheckoutServiceTest {

    private static final double DELTA = 0.01;

    private CheckoutService service;

    @BeforeEach
    void setUp() {
        ProductCatalog catalog = new ProductCatalog(List.of(
                new Product("P-1", "Wireless Mouse", 25.00, 10),
                new Product("P-2", "Mechanical Keyboard", 100.00, 5)
        ));
        service = new CheckoutService(catalog);
    }

    private Customer standardCustomer() {
        return new Customer("C-1", "Standard Kunde", "STANDARD");
    }

    private Customer premiumCustomer() {
        return new Customer("C-2", "Premium Kunde", "PREMIUM");
    }

    @Test
    @DisplayName("Premium Kunde bekommt den in discounts.properties hinterlegten Rabatt")
    void premiumCustomerGetsDiscount() {
        Order order = new Order("O-1", premiumCustomer(), List.of(new OrderLine("P-2", 1)));

        Receipt receipt = service.processOrder(order);

        assertNotNull(receipt, "Erwartete eine Receipt, die Bestellung war eigentlich gueltig");
        assertEquals(100.00, receipt.subtotal(), DELTA);
        assertEquals(10.00, receipt.discount(), DELTA);
        assertEquals(90.00, receipt.total(), DELTA);
    }

    @Test
    @DisplayName("Standard Kunde bekommt keinen Rabatt")
    void standardCustomerGetsNoDiscount() {
        Order order = new Order("O-2", standardCustomer(), List.of(new OrderLine("P-2", 1)));

        Receipt receipt = service.processOrder(order);

        assertNotNull(receipt);
        assertEquals(100.00, receipt.subtotal(), DELTA);
        assertEquals(0.00, receipt.discount(), DELTA);
        assertEquals(100.00, receipt.total(), DELTA);
    }

    @Test
    @DisplayName("Versandkosten fallen an, wenn der Betrag nach Rabatt unter 50 Euro liegt")
    void shippingFeeAppliesBelowThreshold() {
        Order order = new Order("O-3", standardCustomer(), List.of(new OrderLine("P-1", 1)));

        Receipt receipt = service.processOrder(order);

        assertNotNull(receipt);
        assertEquals(25.00, receipt.subtotal(), DELTA);
        assertEquals(29.90, receipt.total(), DELTA);
    }

    @Test
    @DisplayName("Versandkosten entfallen ab genau 50 Euro nach Rabatt")
    void shippingFeeWaivedAtExactThreshold() {
        Order order = new Order("O-4", standardCustomer(), List.of(new OrderLine("P-1", 2)));

        Receipt receipt = service.processOrder(order);

        assertNotNull(receipt);
        assertEquals(50.00, receipt.subtotal(), DELTA);
        assertEquals(50.00, receipt.total(), DELTA,
                "Laut Aufgabenstellung entfaellt der Versand schon ab mindestens 50 Euro, nicht erst darueber");
    }

    @Test
    @DisplayName("Unbekannte Produkt id fuehrt nicht zu einer gueltigen Bestellung")
    void unknownProductIsRejected() {
        Order order = new Order("O-5", standardCustomer(), List.of(new OrderLine("P-999", 1)));

        assertRejected(order);
    }

    @Test
    @DisplayName("Menge ueber Lagerbestand fuehrt nicht zu einer gueltigen Bestellung")
    void insufficientStockIsRejected() {
        Order order = new Order("O-6", standardCustomer(), List.of(new OrderLine("P-2", 999)));

        assertRejected(order);
    }

    // The task description deliberately leaves it open whether an invalid order
    // is signalled through an exception or through a null Receipt, both count
    // as correctly rejected here.
    private void assertRejected(Order order) {
        try {
            Receipt receipt = service.processOrder(order);
            assertNull(receipt, "Eine ungueltige Bestellung haette abgelehnt werden sollen");
        } catch (RuntimeException expected) {
            // also acceptable, some solutions signal this through an exception
        }
    }
}
