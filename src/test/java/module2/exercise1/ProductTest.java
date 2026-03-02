package module2.exercise1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ProductTest {

    // Test case
    // Single scenario that tests a specific behavior or functionality of a unit
    @Test
    public void testReduceStock() {

        //Arrange: Set up the initial conditions (initialize a Product object with 10 units in stock).
        Product product = new Product(1, "Laptop", 999.99, 10);

        //Act: Perform the action to test (reduce stock by 3).
        product.reduceStock(3);

        //Assert: Verify the result (stock should now be 7).
        // Compare the real output with the expected result
        assertEquals(7, product.getStockQuantity(), "The stock count was not correctly updated after reduction.");
    }

}
