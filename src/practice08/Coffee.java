package practice08;

import java.util.Locale;

public class Coffee {
    private String roastType;
    private int volumeMl;
    private double basePrice;

    public Coffee(String roastType, int volumeMl, double basePrice) {
        this.roastType = roastType;
        this.volumeMl = Math.max(0, volumeMl);
        this.basePrice = Math.max(0.0, basePrice);
    }

    public int calculateCalories() {
        return (int) Math.round(volumeMl * 0.02);
    }

    public double calculatePrice() {
        return basePrice;
    }

    public String getRoastType() {
        return roastType;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Кава [%s, %d мл] | Ккал: %d | Ціна: %.2f грн",
                roastType, volumeMl, calculateCalories(), calculatePrice());
    }
}
