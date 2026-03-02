package module2.assignment1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bank {
    private final List<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        accounts.add(account);
    }

    public List<BankAccount> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public double getTotalAssets() {
        double sum = 0.0;
        for (BankAccount a : accounts) {
            sum += a.getBalance();
        }
        return sum;
    }

    public void transfer(BankAccount from, BankAccount to, double amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Accounts cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (amount > from.getBalance()) {
            throw new IllegalArgumentException("Insufficient balance for transfer");
        }

        from.withdraw(amount);
        to.deposit(amount);
    }
}