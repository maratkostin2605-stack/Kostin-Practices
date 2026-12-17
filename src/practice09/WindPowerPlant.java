package practice09;

import java.util.Locale;

public class WindPowerPlant extends AbstractPowerPlant {
    private double windSpeedMs;

    public WindPowerPlant(String stationName, double baseCapacityMw, double windSpeedMs) {
        super(stationName, baseCapacityMw);
        this.windSpeedMs = Math.max(0.0, windSpeedMs);
    }

    @Override
    public double generateMegawatts() {
        if (windSpeedMs < 3.0 || windSpeedMs > 25.0) {
            return 0.0;
        }
        double factor = Math.min(1.0, (windSpeedMs - 3.0) / 12.0);
        return baseCapacityMw * factor;
    }

    public double getWindSpeedMs() {
        return windSpeedMs;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "WindPowerPlant{%s, windSpeed=%.1f m/s}",
                super.toString(), windSpeedMs);
    }
}
