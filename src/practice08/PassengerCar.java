package practice08;

import java.util.Locale;

public class PassengerCar extends Vehicle {
    private int passengerSeats;

    public PassengerCar(String brand, int maxSpeed, double fuelTankCapacity, int passengerSeats) {
        super(brand, maxSpeed, fuelTankCapacity);
        this.passengerSeats = Math.max(1, passengerSeats);
    }

    public int getPassengerSeats() {
        return passengerSeats;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "PassengerCar{%s, seats=%d}",
                super.toString(), passengerSeats);
    }
}
