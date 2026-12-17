package practice08;

import java.util.Locale;

public class FragileParcel extends Parcel {
    private boolean requiresWoodenBox;
    private double insuranceValue;

    public FragileParcel(String trackingCode, double weightKg, boolean requiresWoodenBox, double insuranceValue) {
        super(trackingCode, weightKg);
        this.requiresWoodenBox = requiresWoodenBox;
        this.insuranceValue = Math.max(0.0, insuranceValue);
    }

    @Override
    public double calculateShippingCost() {
        double cost = super.calculateShippingCost() + insuranceValue * 0.015;
        if (requiresWoodenBox) {
            cost += 120.0;
        }
        return cost;
    }

    public boolean isRequiresWoodenBox() {
        return requiresWoodenBox;
    }

    public double getInsuranceValue() {
        return insuranceValue;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Накладна [%s] | Вага: %.2f кг | Страхування: %.2f грн | Обрешітка: %s | Вартість доставки: %.2f грн",
                getTrackingCode(), getWeightKg(), insuranceValue,
                requiresWoodenBox ? "Так" : "Ні", calculateShippingCost());
    }
}
