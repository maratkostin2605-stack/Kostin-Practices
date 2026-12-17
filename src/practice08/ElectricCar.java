package practice08;

import java.util.Locale;

public class ElectricCar extends MotorCar {
    private double batteryCapacityKWh;
    private int rangeKm;

    public ElectricCar(String brand, int year, int horsePower, int doorsCount,
                       double batteryCapacityKWh, int rangeKm) {
        super(brand, year, horsePower, doorsCount);
        this.batteryCapacityKWh = Math.max(0.0, batteryCapacityKWh);
        this.rangeKm = Math.max(0, rangeKm);
    }

    public double getBatteryCapacityKWh() {
        return batteryCapacityKWh;
    }

    public int getRangeKm() {
        return rangeKm;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ElectricCar{%s, battery=%.1f kWh, range=%d km}",
                super.toString(), batteryCapacityKWh, rangeKm);
    }
}
