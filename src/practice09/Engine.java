package practice09;

public class Engine {
    private final String fuelType;
    private final int volumeCc;
    private int rpm;
    private boolean started;

    public Engine(String fuelType, int volumeCc) {
        this.fuelType = (fuelType == null || fuelType.isBlank()) ? "Бензин" : fuelType;
        this.volumeCc = Math.max(100, volumeCc);
        this.rpm = 0;
        this.started = false;
    }

    public void start() {
        this.started = true;
        if (this.rpm < 850) {
            this.rpm = 850;
        }
    }

    public void stop() {
        this.started = false;
        this.rpm = 0;
    }

    public void setRpm(int rpm) {
        if (!started) {
            this.rpm = 0;
            return;
        }
        this.rpm = Math.max(850, Math.min(8000, rpm));
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getVolumeCc() {
        return volumeCc;
    }

    public int getRpm() {
        return rpm;
    }

    public boolean isStarted() {
        return started;
    }

    @Override
    public String toString() {
        return "Engine{fuel='" + fuelType + "', volumeCc=" + volumeCc +
                ", rpm=" + rpm + ", started=" + started + "}";
    }
}
