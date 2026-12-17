package practice08;

import java.util.Locale;

public class StandardTransfer {
    protected double amount;

    public StandardTransfer(double amount) {
        this.amount = Math.max(0.0, amount);
    }

    public double getFee() {
        return amount * 0.01;
    }

    public double getTotalWithFee() {
        return amount + getFee();
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "StandardTransfer{amount=%.2f, fee=%.2f, total=%.2f}",
                amount, getFee(), getTotalWithFee());
    }
}
