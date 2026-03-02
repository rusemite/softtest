package module2.assignment1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BankAccountTest {

    @Test
    void constructor_validInitialBalance_initializesCorrectly() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertEquals(100.0, acc.getBalance(), 1e-9);
        assertEquals("A1", acc.getAccountId());
        assertEquals("Rustem", acc.getOwnerName());
    }

    @Test
    void constructor_negativeInitialBalance_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("A1", "Rustem", -0.01));
    }

    @Test
    void deposit_normalDeposit_increasesBalance() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        acc.deposit(50.0);
        assertEquals(150.0, acc.getBalance(), 1e-9);
    }

    @Test
    void deposit_zero_throwsException() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(0.0));
    }

    @Test
    void deposit_negative_throwsException() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-10.0));
    }

    @Test
    void withdraw_normalWithdrawal_reducesBalance() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        acc.withdraw(30.0);
        assertEquals(70.0, acc.getBalance(), 1e-9);
    }

    @Test
    void withdraw_equalToBalance_succeeds() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        acc.withdraw(100.0);
        assertEquals(0.0, acc.getBalance(), 1e-9);
    }

    @Test
    void withdraw_exceedingBalance_throwsException() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(100.01));
        assertEquals(100.0, acc.getBalance(), 1e-9); // unchanged
    }

    @Test
    void withdraw_zeroOrNegative_throwsException() {
        BankAccount acc = new BankAccount("A1", "Rustem", 100.0);
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> acc.withdraw(0.0)),
                () -> assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-1.0))
        );
        assertEquals(100.0, acc.getBalance(), 1e-9); // unchanged
    }
}