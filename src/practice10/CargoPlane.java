package practice10;

public class CargoPlane implements FlyableUnit {
    private final String model;
    private final double flightSpeedKmh;

    public CargoPlane(String model, double flightSpeedKmh) {
        this.model = (model == null || model.isBlank()) ? "An-124" : model.trim();
        this.flightSpeedKmh = Math.max(0.0, flightSpeedKmh);
    }

    @Override
    public double getFlightSpeedKmh() {
        return flightSpeedKmh;
    }

    public String getModel() {
        return model;
    }
}
