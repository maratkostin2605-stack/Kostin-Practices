package practice10;

public class KineticBody implements EnergyConvertible {
    private final double massKg;
    private final double velocityMs;

    public KineticBody(double massKg, double velocityMs) {
        this.massKg = Math.max(0.0, massKg);
        this.velocityMs = Math.max(0.0, velocityMs);
    }

    @Override
    public double getEnergyJoules() {
        return 0.5 * massKg * velocityMs * velocityMs;
    }
}
