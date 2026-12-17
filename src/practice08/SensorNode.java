package practice08;

import java.util.Locale;

public class SensorNode {
    private String sensorId;
    protected double calibrationOffset;
    private double rawValue;

    public SensorNode(String sensorId, double rawValue, double calibrationOffset) {
        this.sensorId = sensorId;
        this.rawValue = rawValue;
        this.calibrationOffset = calibrationOffset;
    }

    public String getSensorId() {
        return sensorId;
    }

    public double getRawValue() {
        return rawValue;
    }

    public void setRawValue(double rawValue) {
        this.rawValue = rawValue;
    }

    public double getCalibratedValue() {
        return rawValue + calibrationOffset;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "SensorNode{id='%s', raw=%.2f, calibrated=%.2f}",
                sensorId, rawValue, getCalibratedValue());
    }
}
