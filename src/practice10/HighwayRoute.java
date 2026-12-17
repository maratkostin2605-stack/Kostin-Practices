package practice10;

public class HighwayRoute implements Measurable {
    private final double lengthKm;

    public HighwayRoute(double lengthKm) {
        this.lengthKm = Math.max(0.0, lengthKm);
    }

    @Override
    public double getMeasure() {
        return lengthKm;
    }
}
