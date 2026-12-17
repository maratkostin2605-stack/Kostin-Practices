package practice09;

import java.util.Locale;

public class CryptoTransfer extends AbstractTransaction {
    private final double networkGasFee;

    public CryptoTransfer(String txId, double amount, double networkGasFee) {
        super(txId, amount);
        this.networkGasFee = Math.max(0.0, networkGasFee);
    }

    @Override
    public double calculateCommission() {
        return networkGasFee;
    }

    public double getNetworkGasFee() {
        return networkGasFee;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CryptoTransfer{%s, gas=%.2f}", super.toString(), networkGasFee);
    }
}
