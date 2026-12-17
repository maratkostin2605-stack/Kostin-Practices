package practice08;

import java.util.Locale;

public class EcoHeater extends Appliance {
    private boolean ecoModeActive;

    public EcoHeater(String model, double powerWatts, boolean ecoModeActive) {
        super(model, powerWatts);
        this.ecoModeActive = ecoModeActive;
    }

    @Override
    public double getDailyConsumptionKWh(int hours) {
        double baseConsumption = super.getDailyConsumptionKWh(hours);
        if (ecoModeActive) {
            return baseConsumption * 0.75;
        }
        return baseConsumption;
    }

    public boolean isEcoModeActive() {
        return ecoModeActive;
    }

    public void setEcoModeActive(boolean ecoModeActive) {
        this.ecoModeActive = ecoModeActive;
    }

    @Override
    public String toString() {
        String modeLabel = ecoModeActive ? "Увімкнено (-25%)" : "Вимкнено";
        return String.format(Locale.US, "EcoHeater{%s, ecoMode=%s}", super.toString(), modeLabel);
    }
}
