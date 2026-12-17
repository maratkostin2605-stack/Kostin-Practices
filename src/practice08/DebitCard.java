package practice08;

import java.util.Locale;

public class DebitCard extends PaymentCard {
    private double dailyLimit;

    public DebitCard(String cardHolder, double balance, double dailyLimit) {
        super(cardHolder, balance);
        this.dailyLimit = Math.max(0.0, dailyLimit);
    }

    @Override
    public boolean pay(double amount) {
        if (amount > dailyLimit) {
            return false;
        }
        return super.pay(amount);
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "DebitCard{%s, dailyLimit=%.2f}",
                super.toString(), dailyLimit);
    }
}
