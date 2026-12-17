package practice09;

import java.util.Locale;

public class SolarPowerPlant extends AbstractPowerPlant {
    private double sunIntensityFactor;

    public SolarPowerPlant(String stationName, double baseCapacityMw, double sunIntensityFactor) {
        super(stationName, baseCapacityMw);
        this.sunIntensityFactor = Math.max(0.0, Math.min(1.0, sunIntensityFactor));
    }

    @Override
    public double generateMegawatts() {
        return baseCapacityMw * sunIntensityFactor;
    }

    public double getSunIntensityFactor() {
        return sunIntensityFactor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "SolarPowerPlant{%s, sunFactor=%.2f}",
                super.toString(), sunIntensityFactor);
    }
}
