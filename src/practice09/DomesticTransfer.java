package practice09;

import java.util.Locale;

public class DomesticTransfer extends AbstractTransaction {
    public DomesticTransfer(String txId, double amount) {
        super(txId, amount);
    }

    @Override
    public double calculateCommission() {
        double percentCommission = amount * 0.005;
        return Math.max(5.0, percentCommission);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "DomesticTransfer{%s}", super.toString());
    }
}
