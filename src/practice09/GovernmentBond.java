package practice09;

import java.util.Locale;

public class GovernmentBond extends AbstractAsset {
    private final double annualCouponRate;

    public GovernmentBond(String ticker, double investedAmount, double annualCouponRate) {
        super(ticker, investedAmount);
        this.annualCouponRate = Math.max(0.0, annualCouponRate);
    }

    @Override
    public double calculateAnnualReturn() {
        return investedAmount * annualCouponRate;
    }

    public double getAnnualCouponRate() {
        return annualCouponRate;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "GovernmentBond{%s, rate=%.2f%%}",
                super.toString(), annualCouponRate * 100.0);
    }
}

