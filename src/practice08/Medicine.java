package practice08;

import java.util.Locale;

public class Medicine {
    private String name;
    private double price;
    private boolean isExpired;

    public Medicine(String name, double price, boolean isExpired) {
        this.name = name;
        this.price = Math.max(0.0, price);
        this.isExpired = isExpired;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isExpired() {
        return isExpired;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Medicine{name='%s', price=%.2f, expired=%s}",
                name, price, isExpired);
    }
}
