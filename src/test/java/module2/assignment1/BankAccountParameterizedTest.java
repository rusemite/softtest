package module2.assignment1;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            // initialBalance, depositAmount, expectedBalance
            "100.0, 50.0, 150.0",
            "0.0, 100.0, 100.0",
            "250.75, 0.01, 250.76"
    })
    void deposit_validCases_updatesBalance(double initialBalance, double amount, double expected) {
        BankAccount acc = new BankAccount("A1", "Rustem", initialBalance);
        acc.deposit(amount);
        assertEquals(expected, acc.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5})
    void deposit_invalidValues_throw(double amount) {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(amount));
    }

    @ParameterizedTest
    @CsvSource({
            // initialBalance, withdrawAmount, expectedBalance
            "100.0, 50.0, 50.0",
            "100.0, 100.0, 0.0",
            "250.75, 0.01, 250.74"
    })
    void withdraw_validCases_updatesBalance(double initialBalance, double amount, double expected) {
        BankAccount acc = new BankAccount("A1", "Rustem", initialBalance);
        acc.withdraw(amount);
        assertEquals(expected, acc.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5})
    void withdraw_invalidValues_throw(double amount) {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(amount));
    }

    @ParameterizedTest
    @CsvSource({
            // initialBalance, withdrawAmount
            "100.0, 100.01",
            "0.0, 0.01",
            "500.0, 999.0"
    })
    void withdraw_exceedingBalance_throwAndBalanceUnchanged(double initialBalance, double amount) {
        BankAccount acc = new BankAccount("A1", "Rustem", initialBalance);
        double before = acc.getBalance();
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(amount));
        assertEquals(before, acc.getBalance(), 1e-9);
    }
}
