package practice10;

public abstract class AbstractVehicle {
    private final String plateNumber;
    protected double mileageKm;

    public AbstractVehicle(String plateNumber, double mileageKm) {
        this.plateNumber = (plateNumber == null || plateNumber.isBlank()) ? "AA0000AA" : plateNumber.trim();
        this.mileageKm = Math.max(0.0, mileageKm);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public double getMileageKm() {
        return mileageKm;
    }
}
