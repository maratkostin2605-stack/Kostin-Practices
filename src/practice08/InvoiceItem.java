package practice08;

import java.util.Locale;

public class InvoiceItem {
    private String description;
    private int quantity;
    private double unitPrice;
    private double discountPercent;

    public InvoiceItem(String description, int quantity, double unitPrice, double discountPercent) {
        this.description = description;
        setQuantity(quantity);
        setUnitPrice(unitPrice);
        setDiscountPercent(discountPercent);
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = Math.max(0, quantity);
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = Math.max(0.0, unitPrice);
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0.0) {
            this.discountPercent = 0.0;
        } else if (discountPercent > 50.0) {
            this.discountPercent = 50.0;
        } else {
            this.discountPercent = discountPercent;
        }
    }

    public double getFinalAmount() {
        double rawTotal = quantity * unitPrice;
        return rawTotal * (1.0 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (x%d по %.2f грн, знижка %.1f%%) = %.2f грн",
                description, quantity, unitPrice, discountPercent, getFinalAmount());
    }
}
