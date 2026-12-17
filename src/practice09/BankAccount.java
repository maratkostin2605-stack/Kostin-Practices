package practice09;

import java.util.Locale;

public class BankAccount {
    private final String iban;
    private double balance;

    public BankAccount(String iban, double initialBalance) {
        this.iban = (iban == null || iban.isBlank()) ? "UA000000000000000000000000000" : iban;
        this.balance = Math.max(0.0, initialBalance);
    }

    public boolean deposit(double amount) {
        if (amount <= 0.0) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0.0 || this.balance < amount) {
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public String getIban() {
        return iban;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "BankAccount{iban='%s', balance=%.2f}", iban, balance);
    }
}
