package practice09;

import java.util.Locale;

public class PressureSensor extends AbstractSensor {
    private double rawPressureBar;
    private double calibrationFactor;

    public PressureSensor(String location, double minSafe, double maxSafe,
                          double rawPressureBar, double calibrationFactor) {
        super(location, minSafe, maxSafe);
        this.rawPressureBar = rawPressureBar;
        this.calibrationFactor = (calibrationFactor <= 0.0) ? 1.0 : calibrationFactor;
    }

    public void setRawPressureBar(double rawPressureBar) {
        this.rawPressureBar = rawPressureBar;
    }

    @Override
    public double readValue() {
        return rawPressureBar * calibrationFactor;
    }

    @Override
    public String getUnit() {
        return "бар";
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "PressureSensor{%s}", super.toString());
    }
}
