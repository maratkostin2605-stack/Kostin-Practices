package practice09;

public class SmartDevice {
    private final String deviceName;
    private final Battery battery;
    private final Display display;
    private boolean poweredOn;

    public SmartDevice(String deviceName, int capacityMah, int initialCharge,
                       double diagonalInches, int brightnessPercent) {
        this.deviceName = (deviceName == null || deviceName.isBlank()) ? "Смартфон" : deviceName;
        this.battery = new Battery(capacityMah, initialCharge);
        this.display = new Display(diagonalInches, brightnessPercent);
        this.poweredOn = this.battery.getChargePercent() > 0;
    }

    public void watchVideo(int minutes) {
        if (!poweredOn || minutes <= 0) {
            return;
        }
        int intervals = minutes / 10;
        if (intervals > 0) {
            int lossPerInterval = display.getBrightnessPercent() > 70 ? 2 : 1;
            battery.drain(intervals * lossPerInterval);
        }
        if (battery.getChargePercent() == 0) {
            poweredOn = false;
        }
    }

    public void setBrightness(int brightnessPercent) {
        display.setBrightnessPercent(brightnessPercent);
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    @Override
    public String toString() {
        return "SmartDevice{name='" + deviceName + "', poweredOn=" + poweredOn +
                ", " + battery + ", " + display + "}";
    }
}
