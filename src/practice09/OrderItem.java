package practice09;

import java.util.Locale;

public class OrderItem {
    private final String productName;
    private final double unitPrice;
    private int quantity;

    public OrderItem(String productName, double unitPrice, int quantity) {
        this.productName = (productName == null || productName.isBlank()) ? "Товар" : productName.trim();
        this.unitPrice = Math.max(0.0, unitPrice);
        this.quantity = Math.max(1, quantity);
    }

    public void addQuantity(int extraQty) {
        if (extraQty > 0) {
            this.quantity += extraQty;
        }
    }

    public double getItemTotal() {
        return unitPrice * quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%-20s x%-3d ціна: %7.2f | сума: %8.2f",
                productName, quantity, unitPrice, getItemTotal());
    }
}
