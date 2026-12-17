package practice09;

import java.util.Locale;

public class RadiationSensor extends AbstractSensor {
    private double backgroundMicroSvPerHour;

    public RadiationSensor(String location, double minSafe, double maxSafe,
                           double backgroundMicroSvPerHour) {
        super(location, minSafe, maxSafe);
        this.backgroundMicroSvPerHour = Math.max(0.0, backgroundMicroSvPerHour);
    }

    public void setBackgroundMicroSvPerHour(double value) {
        this.backgroundMicroSvPerHour = Math.max(0.0, value);
    }

    @Override
    public double readValue() {
        return backgroundMicroSvPerHour;
    }

    @Override
    public String getUnit() {
        return "мкЗв/год";
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "RadiationSensor{%s}", super.toString());
    }
}
