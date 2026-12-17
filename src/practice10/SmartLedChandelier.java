package practice10;

public class SmartLedChandelier extends AbstractSmartAppliance implements Dimmable {
    private int brightnessPercent;
    private final double maxWatts;

    public SmartLedChandelier(String room, String model, boolean poweredOn, int brightnessPercent, double maxWatts) {
        super(room, model, poweredOn);
        this.maxWatts = Math.max(1.0, maxWatts);
        setBrightness(brightnessPercent);
    }

    @Override
    public void setBrightness(int percent) {
        this.brightnessPercent = Math.max(0, Math.min(100, percent));
    }

    @Override
    public double getCurrentWatts() {
        if (!poweredOn) {
            return 0.0;
        }
        return maxWatts * (brightnessPercent / 100.0);
    }
}
