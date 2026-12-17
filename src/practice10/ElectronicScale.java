package practice10;

import java.util.Locale;

public class ElectronicScale extends AbstractLabDevice implements Calibratable, SelfDiagnostic {
    private double offset;
    private boolean calibrated;

    public ElectronicScale(String inventoryCode) {
        super(inventoryCode);
        this.offset = 0.0;
        this.calibrated = false;
    }

    @Override
    public void calibrate(double referenceValue) {
        this.offset = referenceValue;
        this.calibrated = true;
        System.out.printf(Locale.US, "  Ваги %s відкалібровано на еталон %.2f г%n", getInventoryCode(), offset);
    }

    @Override
    public boolean runSelfCheck() {
        return calibrated;
    }

    @Override
    public void performMeasurement() {
        System.out.printf(Locale.US, "  Ваги %s виконали електронне зважування (еталон %.2f г)%n",
                getInventoryCode(), offset);
    }
}
