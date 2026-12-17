package practice09;

import java.util.Locale;

public class ChemicalThruster extends AbstractThruster {
    private final double thrustKn;
    private final double fuelBurnRate;

    public ChemicalThruster(String thrusterId, double thrustKn, double fuelBurnRate) {
        super(thrusterId);
        this.thrustKn = Math.max(0.0, thrustKn);
        this.fuelBurnRate = Math.max(0.0, fuelBurnRate);
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return fuelBurnRate;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ChemicalThruster{%s}", super.toString());
    }
}
