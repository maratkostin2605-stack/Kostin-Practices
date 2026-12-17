package practice08;

import java.util.Locale;

public class Parcel {
    private String trackingCode;
    private double weightKg;

    public Parcel(String trackingCode, double weightKg) {
        this.trackingCode = trackingCode;
        this.weightKg = Math.max(0.0, weightKg);
    }

    public double calculateShippingCost() {
        return 50.0 + weightKg * 12.0;
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public double getWeightKg() {
        return weightKg;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Parcel{code='%s', weight=%.2f кг, cost=%.2f грн}",
                trackingCode, weightKg, calculateShippingCost());
    }
}
