package practice10;

public class BatteryCell implements EnergyConvertible {
    private final double capacityWh;

    public BatteryCell(double capacityWh) {
        this.capacityWh = Math.max(0.0, capacityWh);
    }

    @Override
    public double getEnergyJoules() {
        return capacityWh * 3600.0;
    }
}
