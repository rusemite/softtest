package module2.assignment1;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class TransferParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            // fromBalance, toBalance, amount, shouldSucceed
            "500.0, 10.0, 100.0, true",
            "500.0, 10.0, 500.0, true",
            "500.0, 10.0, 500.01, false",
            "500.0, 10.0, -50.0, false"
    })
    void transfer_parameterizedCases(double fromBalance, double toBalance, double amount, boolean shouldSucceed) {
        Bank bank = new Bank();
        BankAccount from = new BankAccount("A1", "From", fromBalance);
        BankAccount to = new BankAccount("A2", "To", toBalance);

        double fromBefore = from.getBalance();
        double toBefore = to.getBalance();

        if (shouldSucceed) {
            bank.transfer(from, to, amount);
            assertEquals(fromBefore - amount, from.getBalance(), 1e-9);
            assertEquals(toBefore + amount, to.getBalance(), 1e-9);
        } else {
            assertThrows(IllegalArgumentException.class, () -> bank.transfer(from, to, amount));
            assertEquals(fromBefore, from.getBalance(), 1e-9);
            assertEquals(toBefore, to.getBalance(), 1e-9);
        }
    }
}
