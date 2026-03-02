package module2.exercise3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @ParameterizedTest(name = "Constructor: orderId={0}, amount={1}")
    @CsvSource({
            "1, 1000",
            "2, 0"
    })
    @DisplayName("Constructor initializes correctly for valid inputs")
    void constructor_validInput_initializesCorrectly(int orderId, double amount) {
        Order order = new Order(orderId, amount);

        assertAll("Order initialization",
                () -> assertEquals(orderId, order.getOrderId()),
                () -> assertEquals(amount, order.getTotalAmount(), 0.001)
        );
    }

    @ParameterizedTest(name = "Constructor throws exception for amount={0}")
    @ValueSource(doubles = {-1, -100})
    @DisplayName("Constructor throws exception for negative amount")
    void constructor_negativeAmount_throwsException(double amount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Order(1, amount));
    }

    @ParameterizedTest(name = "Initial=1000, Discount={0}, Expected={1}")
    @CsvSource({
            "100, 900",
            "0, 1000",
            "1000, 0"
    })
    @DisplayName("applyDiscount reduces total amount correctly")
    void applyDiscount_validDiscount(double discount, double expectedAmount) {
        Order order = new Order(1, 1000);

        order.applyDiscount(discount);

        assertEquals(expectedAmount, order.getTotalAmount(), 0.001);
    }

    @ParameterizedTest(name = "applyDiscount throws exception for discount={0}")
    @ValueSource(doubles = {-10, 1500})
    @DisplayName("applyDiscount throws exception for invalid discount")
    void applyDiscount_invalidDiscount_throwsException(double discount) {
        Order order = new Order(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> order.applyDiscount(discount));
    }

    @ParameterizedTest(name = "Initial=1000, TaxRate={0}, Expected={1}")
    @CsvSource({
            "0.05, 1050",
            "0.1, 1100",
            "0, 1000"
    })
    @DisplayName("applyTax increases total amount correctly")
    void applyTax_validTax(double taxRate, double expectedAmount) {
        Order order = new Order(1, 1000);

        order.applyTax(taxRate);

        assertEquals(expectedAmount, order.getTotalAmount(), 0.001);
    }

    @ParameterizedTest(name = "applyTax throws exception for taxRate={0}")
    @ValueSource(doubles = {-0.1, -1})
    @DisplayName("applyTax throws exception for negative tax rate")
    void applyTax_invalidTax_throwsException(double taxRate) {
        Order order = new Order(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> order.applyTax(taxRate));
    }

    @ParameterizedTest(name = "Initial=500, ItemPrice={0}, Expected={1}")
    @CsvSource({
            "200, 700",       // Normal
            "0, 500",         // Boundary
            "499.99, 999.99"  // Normal
    })
    @DisplayName("addItem increases total amount correctly")
    void addItem_validPrice(double price, double expectedAmount) {
        Order order = new Order(1, 500);

        order.addItem(price);

        assertEquals(expectedAmount, order.getTotalAmount(), 0.001);
    }

    @ParameterizedTest(name = "addItem throws exception for price={0}")
    @ValueSource(doubles = {-1, -100})
    @DisplayName("addItem throws exception for negative price")
    void addItem_invalidPrice_throwsException(double price) {
        Order order = new Order(1, 500);

        assertThrows(IllegalArgumentException.class,
                () -> order.addItem(price));
    }

    @ParameterizedTest(name = "Initial=500, RemovePrice={0}, Expected={1}")
    @CsvSource({
            "200, 300",
            "0, 500",
            "500, 0"
    })
    @DisplayName("removeItem decreases total amount correctly")
    void removeItem_validPrice(double price, double expectedAmount) {
        Order order = new Order(1, 500);

        order.removeItem(price);

        assertEquals(expectedAmount, order.getTotalAmount(), 0.001);
    }

    @ParameterizedTest(name = "removeItem throws exception for price={0}")
    @ValueSource(doubles = {-1, 600})
    @DisplayName("removeItem throws exception for invalid price")
    void removeItem_invalidPrice_throwsException(double price) {
        Order order = new Order(1, 500);

        assertThrows(IllegalArgumentException.class,
                () -> order.removeItem(price));
    }
}
