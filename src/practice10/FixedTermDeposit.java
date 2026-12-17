package practice10;

public class FixedTermDeposit extends AbstractFinancialInstrument implements DividendPaying {
    private final double principalUah;
    private final double annualRate;

    public FixedTermDeposit(String ticker, int quantity, double principalUah, double annualRate) {
        super(ticker, quantity);
        this.principalUah = Math.max(0.0, principalUah);
        this.annualRate = Math.max(0.0, annualRate);
    }

    @Override
    public double getMarketValueUah() {
        return principalUah * Math.max(1, quantity);
    }

    @Override
    public double calculateAnnualDividend() {
        return getMarketValueUah() * annualRate;
    }
}
