package practice08;

import java.util.Locale;

public class DiscountedWarehouseItem extends WarehouseItem {
    private String markdownReason;
    private double discountPercent;

    public DiscountedWarehouseItem(String name, int quantity, double[] priceHistory,
                                   String markdownReason, double discountPercent) {
        super(name, quantity, priceHistory);
        this.markdownReason = markdownReason;
        if (discountPercent < 0.0) {
            this.discountPercent = 0.0;
        } else if (discountPercent > 100.0) {
            this.discountPercent = 100.0;
        } else {
            this.discountPercent = discountPercent;
        }
    }

    public double calculateClearanceTotal() {
        double discountedUnitPrice = getAveragePurchasePrice() * (1.0 - discountPercent / 100.0);
        return discountedUnitPrice * getQuantity();
    }

    public String getMarkdownReason() {
        return markdownReason;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "DiscountedWarehouseItem{%s, reason='%s', discount=%.1f%%, clearanceTotal=%.2f}",
                super.toString(), markdownReason, discountPercent, calculateClearanceTotal());
    }
}
