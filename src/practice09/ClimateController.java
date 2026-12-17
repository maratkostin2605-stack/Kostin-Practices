package practice09;

import java.util.Locale;

public class ClimateController {
    private final TemperatureSensor sensor;
    private final HeatingUnit heatingUnit;
    private double targetTemp;

    public ClimateController(double initialTemp, double heatingPowerKw, double targetTemp) {
        this.sensor = new TemperatureSensor(initialTemp);
        this.heatingUnit = new HeatingUnit(heatingPowerKw);
        this.targetTemp = targetTemp;
    }

    public void setTargetTemp(double targetTemp) {
        this.targetTemp = targetTemp;
    }

    public void updateSensorTemp(double newTemp) {
        sensor.setCurrentTemp(newTemp);
        regulate();
    }

    public void regulate() {
        double currentTemp = sensor.getCurrentTemp();
        if (currentTemp < targetTemp - 0.5) {
            heatingUnit.turnOn();
        } else if (currentTemp >= targetTemp) {
            heatingUnit.turnOff();
        }
    }

    public double getTargetTemp() {
        return targetTemp;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ClimateController{target=%.1f°C, %s, %s}",
                targetTemp, sensor, heatingUnit);
    }
}
