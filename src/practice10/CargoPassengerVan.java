package practice10;

public class CargoPassengerVan extends AbstractVehicle implements CargoCarrier, PassengerCarrier {
    private final double maxPayloadTons;
    private final int seatCount;

    public CargoPassengerVan(String plateNumber, double mileageKm, double maxPayloadTons, int seatCount) {
        super(plateNumber, mileageKm);
        this.maxPayloadTons = Math.max(0.1, maxPayloadTons);
        this.seatCount = Math.max(1, seatCount);
    }

    @Override
    public double getMaxPayloadTons() {
        return maxPayloadTons;
    }

    @Override
    public int getSeatCount() {
        return seatCount;
    }
}
