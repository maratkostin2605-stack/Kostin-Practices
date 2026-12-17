package practice09;

import java.util.Locale;

public abstract class AbstractPowerPlant {
    private final String stationName;
    protected double baseCapacityMw;

    public AbstractPowerPlant(String stationName, double baseCapacityMw) {
        this.stationName = (stationName == null || stationName.isBlank()) ? "Електростанція" : stationName.trim();
        this.baseCapacityMw = Math.max(0.0, baseCapacityMw);
    }

    public abstract double generateMegawatts();

    public double calculateDailyProfit(double tariffPerMwh) {
        double safeTariff = Math.max(0.0, tariffPerMwh);
        return generateMegawatts() * 24.0 * safeTariff;
    }

    public String getStationName() {
        return stationName;
    }

    public double getBaseCapacityMw() {
        return baseCapacityMw;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "name='%s', baseCapacity=%.2f MW, currentGen=%.2f MW",
                stationName, baseCapacityMw, generateMegawatts());
    }
}
