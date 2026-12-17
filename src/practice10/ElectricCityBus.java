package practice10;

public class ElectricCityBus extends AbstractVehicle implements PassengerCarrier, ElectricPowered {
    private final int seatCount;
    private final double batteryCapacityKwh;

    public ElectricCityBus(String plateNumber, double mileageKm, int seatCount, double batteryCapacityKwh) {
        super(plateNumber, mileageKm);
        this.seatCount = Math.max(1, seatCount);
        this.batteryCapacityKwh = Math.max(1.0, batteryCapacityKwh);
    }

    @Override
    public int getSeatCount() {
        return seatCount;
    }

    @Override
    public double getBatteryCapacityKwh() {
        return batteryCapacityKwh;
    }
}
