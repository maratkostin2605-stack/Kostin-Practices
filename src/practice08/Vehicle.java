package practice08;

import java.util.Locale;

public class Vehicle {
    protected String brand;
    protected int maxSpeed;
    protected double fuelTankCapacity;

    public Vehicle(String brand, int maxSpeed, double fuelTankCapacity) {
        this.brand = brand;
        this.maxSpeed = Math.max(0, maxSpeed);
        this.fuelTankCapacity = Math.max(0.0, fuelTankCapacity);
    }

    public String getBrand() {
        return brand;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public double getFuelTankCapacity() {
        return fuelTankCapacity;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Vehicle{brand='%s', maxSpeed=%d, fuelTankCapacity=%.1f}",
                brand, maxSpeed, fuelTankCapacity);
    }
}
