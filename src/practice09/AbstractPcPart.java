package practice09;

import java.util.Locale;

public abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = (model == null || model.isBlank()) ? "Комплектуюче" : model.trim();
        this.priceUah = Math.max(0.0, priceUah);
    }

    public abstract int getPowerConsumptionWatts();

    public String getModel() {
        return model;
    }

    public double getPriceUah() {
        return priceUah;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%.2f грн, %d Вт)",
                model, priceUah, getPowerConsumptionWatts());
    }
}
