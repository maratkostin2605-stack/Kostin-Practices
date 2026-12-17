package practice09;

import java.util.Locale;

public class HeatingUnit {
    private boolean heatingOn;
    private double powerKw;

    public HeatingUnit(double powerKw) {
        this.powerKw = Math.max(0.1, powerKw);
        this.heatingOn = false;
    }

    public void turnOn() {
        this.heatingOn = true;
    }

    public void turnOff() {
        this.heatingOn = false;
    }

    public boolean isHeatingOn() {
        return heatingOn;
    }

    public double getPowerKw() {
        return powerKw;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "HeatingUnit{heatingOn=%s, power=%.1f kW}", heatingOn, powerKw);
    }
}
