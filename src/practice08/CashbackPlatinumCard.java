package practice08;

import java.util.Locale;

public class CashbackPlatinumCard extends DebitCard {
    private double cashbackPercent;
    private double accumulatedCashback;

    public CashbackPlatinumCard(String cardHolder, double balance, double dailyLimit, double cashbackPercent) {
        super(cardHolder, balance, dailyLimit);
        this.cashbackPercent = Math.max(0.0, cashbackPercent);
        this.accumulatedCashback = 0.0;
    }

    @Override
    public boolean pay(double amount) {
        boolean paid = super.pay(amount);
        if (paid) {
            accumulatedCashback += amount * (cashbackPercent / 100.0);
        }
        return paid;
    }

    public double getCashbackPercent() {
        return cashbackPercent;
    }

    public double getAccumulatedCashback() {
        return accumulatedCashback;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CashbackPlatinumCard{%s, cashback=%.1f%%, accumulated=%.2f}",
                super.toString(), cashbackPercent, accumulatedCashback);
    }
}
