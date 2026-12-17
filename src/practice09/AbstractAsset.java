package practice09;

import java.util.Locale;

public abstract class AbstractAsset {
    private final String ticker;
    protected double investedAmount;

    public AbstractAsset(String ticker, double investedAmount) {
        this.ticker = (ticker == null || ticker.isBlank()) ? "ASSET" : ticker.trim().toUpperCase(Locale.US);
        this.investedAmount = Math.max(0.0, investedAmount);
    }

    public abstract double calculateAnnualReturn();

    public String getTicker() {
        return ticker;
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ticker='%s', invested=%.2f, annualReturn=%.2f",
                ticker, investedAmount, calculateAnnualReturn());
    }
}
