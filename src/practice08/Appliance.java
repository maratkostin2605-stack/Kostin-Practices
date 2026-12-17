package practice08;

import java.util.Locale;

public class Appliance {
    private String model;
    private double powerWatts;

    public Appliance(String model, double powerWatts) {
        this.model = model;
        this.powerWatts = Math.max(0.0, powerWatts);
    }

    public double getDailyConsumptionKWh(int hours) {
        if (hours <= 0) {
            return 0.0;
        }
        return (powerWatts * hours) / 1000.0;
    }

    public String getModel() {
        return model;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Appliance{model='%s', powerWatts=%.1f}", model, powerWatts);
    }
}
