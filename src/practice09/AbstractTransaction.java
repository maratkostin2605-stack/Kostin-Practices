package practice09;

import java.util.Locale;

public abstract class AbstractTransaction {
    private final String txId;
    protected final double amount;

    public AbstractTransaction(String txId, double amount) {
        this.txId = (txId == null || txId.isBlank()) ? "TX-000" : txId.trim();
        this.amount = Math.max(0.0, amount);
    }

    public abstract double calculateCommission();

    public final double getTotalDebit() {
        return amount + calculateCommission();
    }

    public String getTxId() {
        return txId;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "txId='%s', amount=%.2f, commission=%.2f, totalDebit=%.2f",
                txId, amount, calculateCommission(), getTotalDebit());
    }
}
