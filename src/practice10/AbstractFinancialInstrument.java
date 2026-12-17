package practice10;

public abstract class AbstractFinancialInstrument {
    private final String ticker;
    protected int quantity;

    public AbstractFinancialInstrument(String ticker, int quantity) {
        this.ticker = (ticker == null || ticker.isBlank()) ? "ASSET" : ticker.trim();
        this.quantity = Math.max(0, quantity);
    }

    public abstract double getMarketValueUah();

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }
}

