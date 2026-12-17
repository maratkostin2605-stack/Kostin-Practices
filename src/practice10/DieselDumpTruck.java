package practice10;

public class DieselDumpTruck extends AbstractVehicle implements CargoCarrier {
    private final double maxPayloadTons;

    public DieselDumpTruck(String plateNumber, double mileageKm, double maxPayloadTons) {
        super(plateNumber, mileageKm);
        this.maxPayloadTons = Math.max(0.1, maxPayloadTons);
    }

    @Override
    public double getMaxPayloadTons() {
        return maxPayloadTons;
    }
}
