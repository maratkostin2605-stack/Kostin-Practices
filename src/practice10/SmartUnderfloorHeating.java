package practice10;

public class SmartUnderfloorHeating extends AbstractSmartAppliance implements HeatingCapable {
    private double targetTemperatureC;
    private final double wattsPerDegree;

    public SmartUnderfloorHeating(String room, String model, boolean poweredOn,
                                  double targetTemperatureC, double wattsPerDegree) {
        super(room, model, poweredOn);
        this.wattsPerDegree = Math.max(1.0, wattsPerDegree);
        setTargetTemperature(targetTemperatureC);
    }

    @Override
    public void setTargetTemperature(double celsius) {
        this.targetTemperatureC = Math.max(5.0, Math.min(40.0, celsius));
    }

    @Override
    public double getCurrentWatts() {
        if (!poweredOn) {
            return 0.0;
        }
        return Math.max(0.0, (targetTemperatureC - 15.0) * wattsPerDegree);
    }
}
