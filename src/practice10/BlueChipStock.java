package practice10;

public class BlueChipStock extends AbstractFinancialInstrument implements Tradable, DividendPaying {
    private final double pricePerShareUah;
    private final double dividendPerShareUah;

    public BlueChipStock(String ticker, int quantity, double pricePerShareUah, double dividendPerShareUah) {
        super(ticker, quantity);
        this.pricePerShareUah = Math.max(0.0, pricePerShareUah);
        this.dividendPerShareUah = Math.max(0.0, dividendPerShareUah);
    }

    @Override
    public double getMarketValueUah() {
        return quantity * pricePerShareUah;
    }

    @Override
    public boolean buy(int qty) {
        if (qty <= 0) {
            return false;
        }
        quantity += qty;
        return true;
    }

    @Override
    public boolean sell(int qty) {
        if (qty <= 0 || qty > quantity) {
            return false;
        }
        quantity -= qty;
        return true;
    }

    @Override
    public double calculateAnnualDividend() {
        return quantity * dividendPerShareUah;
    }
}
