package practice08;

import java.util.Locale;

public class PaymentCard {
    private String cardHolder;
    protected double balance;

    public PaymentCard(String cardHolder, double balance) {
        this.cardHolder = cardHolder;
        this.balance = Math.max(0.0, balance);
    }

    public boolean pay(double amount) {
        if (amount <= 0.0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "PaymentCard{holder='%s', balance=%.2f}",
                cardHolder, balance);
    }
}
