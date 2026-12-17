package practice10;

public class GlassThermometer extends AbstractLabDevice {
    public GlassThermometer(String inventoryCode) {
        super(inventoryCode);
    }

    @Override
    public void performMeasurement() {
        System.out.println("  Термометр " + getInventoryCode() + " виміряв температуру за ртутною шкалою");
    }
}
