package practice08;

import java.util.Locale;

public class CargoTruck extends Vehicle {
    private double maxLoadTons;

    public CargoTruck(String brand, int maxSpeed, double fuelTankCapacity, double maxLoadTons) {
        super(brand, maxSpeed, fuelTankCapacity);
        this.maxLoadTons = Math.max(0.0, maxLoadTons);
    }

    public double calculateFullLoadFuelConsumption(double distanceKm) {
        if (distanceKm <= 0.0) {
            return 0.0;
        }
        double baseConsumptionPer100Km = 22.0;
        double loadFactor = 1.0 + maxLoadTons * 0.04;
        return (distanceKm / 100.0) * baseConsumptionPer100Km * loadFactor;
    }

    public double getMaxLoadTons() {
        return maxLoadTons;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CargoTruck{%s, maxLoadTons=%.1f}",
                super.toString(), maxLoadTons);
    }
}
