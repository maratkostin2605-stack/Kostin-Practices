package practice09;

import java.util.Locale;

public class DividendStock extends AbstractAsset {
    private final double expectedGrowthRate;
    private final double dividendYieldRate;
    private final double taxRate;

    public DividendStock(String ticker, double investedAmount,
                         double expectedGrowthRate, double dividendYieldRate, double taxRate) {
        super(ticker, investedAmount);
        this.expectedGrowthRate = expectedGrowthRate;
        this.dividendYieldRate = Math.max(0.0, dividendYieldRate);
        this.taxRate = Math.max(0.0, Math.min(0.9, taxRate));
    }

    @Override
    public double calculateAnnualReturn() {
        double grossReturn = investedAmount * (expectedGrowthRate + dividendYieldRate);
        return grossReturn * (1.0 - taxRate);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "DividendStock{%s, growth=%.2f%%, div=%.2f%%, tax=%.2f%%}",
                super.toString(), expectedGrowthRate * 100.0, dividendYieldRate * 100.0, taxRate * 100.0);
    }
}
