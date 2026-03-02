package module2.assignment1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BankTest {

    @Test
    void addAccount_accountsAddedCorrectly() {
        Bank bank = new Bank();
        BankAccount a1 = new BankAccount("A1", "Rustem", 100.0);
        BankAccount a2 = new BankAccount("A2", "Aru", 50.0);

        bank.addAccount(a1);
        bank.addAccount(a2);

        assertEquals(2, bank.getAccounts().size());
        assertTrue(bank.getAccounts().contains(a1));
        assertTrue(bank.getAccounts().contains(a2));
    }

    @Test
    void getTotalAssets_calculatesCorrectly() {
        Bank bank = new Bank();
        bank.addAccount(new BankAccount("A1", "Rustem", 100.0));
        bank.addAccount(new BankAccount("A2", "Aru", 50.5));
        bank.addAccount(new BankAccount("A3", "Dana", 0.0));

        assertEquals(150.5, bank.getTotalAssets(), 1e-9);
    }

    @Test
    void transfer_validAmount_succeeds() {
        Bank bank = new Bank();
        BankAccount from = new BankAccount("A1", "Rustem", 200.0);
        BankAccount to = new BankAccount("A2", "Aru", 10.0);
        bank.addAccount(from);
        bank.addAccount(to);

        bank.transfer(from, to, 50.0);

        assertEquals(150.0, from.getBalance(), 1e-9);
        assertEquals(60.0, to.getBalance(), 1e-9);
    }

    @Test
    void transfer_insufficientBalance_failsAndDoesNotChangeBalances() {
        Bank bank = new Bank();
        BankAccount from = new BankAccount("A1", "Rustem", 50.0);
        BankAccount to = new BankAccount("A2", "Aru", 10.0);

        double fromBefore = from.getBalance();
        double toBefore = to.getBalance();

        assertThrows(IllegalArgumentException.class, () -> bank.transfer(from, to, 50.01));

        assertEquals(fromBefore, from.getBalance(), 1e-9);
        assertEquals(toBefore, to.getBalance(), 1e-9);
    }

    @Test
    void transfer_invalidAmount_throwsAndDoesNotChangeBalances() {
        Bank bank = new Bank();
        BankAccount from = new BankAccount("A1", "Rustem", 50.0);
        BankAccount to = new BankAccount("A2", "Aru", 10.0);

        double fromBefore = from.getBalance();
        double toBefore = to.getBalance();

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> bank.transfer(from, to, 0.0)),
                () -> assertThrows(IllegalArgumentException.class, () -> bank.transfer(from, to, -5.0))
        );

        assertEquals(fromBefore, from.getBalance(), 1e-9);
        assertEquals(toBefore, to.getBalance(), 1e-9);
    }
}