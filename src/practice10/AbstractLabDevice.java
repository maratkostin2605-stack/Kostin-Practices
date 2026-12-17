package practice10;

public abstract class AbstractLabDevice {
    private final String inventoryCode;

    public AbstractLabDevice(String inventoryCode) {
        this.inventoryCode = (inventoryCode == null || inventoryCode.isBlank()) ? "LAB-000" : inventoryCode.trim();
    }

    public abstract void performMeasurement();

    public String getInventoryCode() {
        return inventoryCode;
    }
}
