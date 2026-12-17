package practice10;

public class TechGrowthStock extends AbstractFinancialInstrument implements Tradable {
    private final double pricePerShareUah;

    public TechGrowthStock(String ticker, int quantity, double pricePerShareUah) {
        super(ticker, quantity);
        this.pricePerShareUah = Math.max(0.0, pricePerShareUah);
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
}
