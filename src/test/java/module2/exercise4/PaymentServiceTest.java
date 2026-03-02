package module2.exercise4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    private final PaymentService paymentService = new PaymentService();

    @Test
    void validPaymentShouldMarkOrderPaid() {
        Order order = new Order("1", 100);
        paymentService.processPayment(order, 100);
        assertEquals("PAID", order.getStatus());
    }

    @Test
    void lowerPaymentShouldMarkOrderFailed() {
        Order order = new Order("1", 100);
        paymentService.processPayment(order, 50);
        assertEquals("FAILED", order.getStatus());
    }

    @Test
    void zeroPaymentShouldThrowException() {
        Order order = new Order("1", 100);

        assertThrows(IllegalArgumentException.class,
                () -> paymentService.processPayment(order, 0));
    }

    @Test
    void negativePaymentShouldThrowException() {
        Order order = new Order("1", 100);

        assertThrows(IllegalArgumentException.class,
                () -> paymentService.processPayment(order, -10));
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, 100.0, PAID",
            "100.0, 150.0, PAID",
            "100.0, 99.99, FAILED"
    })
    void testMultiplePaymentScenarios(double orderAmount,
                                      double paymentAmount,
                                      String expectedStatus) {

        Order order = new Order("1", orderAmount);

        paymentService.processPayment(order, paymentAmount);

        assertEquals(expectedStatus, order.getStatus());
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, 0.0",
            "100.0, -10.0"
    })
    void testInvalidPayments(double orderAmount,
                             double paymentAmount) {

        Order order = new Order("1", orderAmount);

        assertThrows(IllegalArgumentException.class,
                () -> paymentService.processPayment(order, paymentAmount));
    }
}