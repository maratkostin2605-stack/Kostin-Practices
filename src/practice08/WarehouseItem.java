package practice08;

import java.util.Arrays;
import java.util.Locale;

public class WarehouseItem {
    private String name;
    private int quantity;
    private double[] priceHistory;

    public WarehouseItem(String name, int quantity, double[] priceHistory) {
        this.name = name;
        this.quantity = Math.max(0, quantity);
        setPriceHistory(priceHistory);
    }

    public void setPriceHistory(double[] history) {
        if (history == null) {
            this.priceHistory = new double[0];
            return;
        }
        this.priceHistory = new double[history.length];
        for (int i = 0; i < history.length; i++) {
            this.priceHistory[i] = Math.max(0.0, history[i]);
        }
    }

    public double[] getPriceHistory() {
        double[] copy = new double[priceHistory.length];
        for (int i = 0; i < priceHistory.length; i++) {
            copy[i] = priceHistory[i];
        }
        return copy;
    }

    public double getAveragePurchasePrice() {
        if (priceHistory == null || priceHistory.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double price : priceHistory) {
            sum += price;
        }
        return sum / priceHistory.length;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "WarehouseItem{name='%s', qty=%d, history=%s, avgPrice=%.2f}",
                name, quantity, Arrays.toString(priceHistory), getAveragePurchasePrice());
    }
}
