package practice09;

import java.util.Locale;

public class TemperatureSensor {
    private double currentTemp;

    public TemperatureSensor(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public void setCurrentTemp(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public double getCurrentTemp() {
        return currentTemp;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "TemperatureSensor{temp=%.1f°C}", currentTemp);
    }
}
