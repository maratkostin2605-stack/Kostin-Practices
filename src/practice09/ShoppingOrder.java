package practice09;

import java.util.Locale;

public class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxItems) {
        this.items = new OrderItem[Math.max(1, maxItems)];
        this.itemCount = 0;
    }

    public ShoppingOrder() {
        this(10);
    }

    public void addItem(String name, double price, int qty) {
        if (name == null || name.isBlank() || qty <= 0) {
            return;
        }
        String trimmedName = name.trim();
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equalsIgnoreCase(trimmedName)) {
                items[i].addQuantity(qty);
                return;
            }
        }
        if (itemCount < items.length) {
            items[itemCount++] = new OrderItem(trimmedName, price, qty);
        }
    }

    public double calculateGrandTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getItemTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ФІСКАЛЬНИЙ ЧЕК ===").append(System.lineSeparator());
        for (int i = 0; i < itemCount; i++) {
            sb.append(i + 1).append(". ").append(items[i]).append(System.lineSeparator());
        }
        sb.append("----------------------").append(System.lineSeparator());
        sb.append(String.format(Locale.US, "РАЗОМ ДО СПЛАТИ: %.2f грн", calculateGrandTotal()));
        return sb.toString();
    }
}
