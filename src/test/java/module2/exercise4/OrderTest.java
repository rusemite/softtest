package module2.exercise4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void orderShouldInitializeWithNewStatus() {
        Order order = new Order("1", 100);
        assertEquals("NEW", order.getStatus());
    }

    @Test
    void zeroAmountShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("1", 0));
    }

    @Test
    void negativeAmountShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("1", -10));
    }

    @Test
    void markPaidShouldChangeStatus() {
        Order order = new Order("1", 100);
        order.markPaid();
        assertEquals("PAID", order.getStatus());
    }

    @Test
    void markFailedShouldChangeStatus() {
        Order order = new Order("1", 100);
        order.markFailed();
        assertEquals("FAILED", order.getStatus());
    }
}