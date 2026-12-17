package practice09;

import java.util.Locale;

public abstract class AbstractSensor {
    private final String location;
    private final double minSafe;
    private final double maxSafe;

    public AbstractSensor(String location, double minSafe, double maxSafe) {
        this.location = (location == null || location.isBlank()) ? "Локація" : location.trim();
        if (minSafe > maxSafe) {
            this.minSafe = maxSafe;
            this.maxSafe = minSafe;
        } else {
            this.minSafe = minSafe;
            this.maxSafe = maxSafe;
        }
    }

    public abstract double readValue();

    public abstract String getUnit();

    public final boolean isAlarmTriggered() {
        double val = readValue();
        return val < minSafe || val > maxSafe;
    }

    public String getLocation() {
        return location;
    }

    public double getMinSafe() {
        return minSafe;
    }

    public double getMaxSafe() {
        return maxSafe;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "loc='%s', val=%.2f %s, safe=[%.2f; %.2f], alarm=%s",
                location, readValue(), getUnit(), minSafe, maxSafe, isAlarmTriggered());
    }
}
