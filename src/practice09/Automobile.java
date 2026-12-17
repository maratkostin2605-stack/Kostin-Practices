package practice09;

import java.util.Locale;

public class Automobile {
    private final String model;
    private double speed;
    private final Engine engine;

    public Automobile(String model, String fuelType, int volumeCc) {
        this.model = (model == null || model.isBlank()) ? "Автомобіль" : model;
        this.speed = 0.0;
        this.engine = new Engine(fuelType, volumeCc);
    }

    public void startEngine() {
        engine.start();
    }

    public void stopEngine() {
        engine.stop();
        this.speed = 0.0;
    }

    public void accelerate(double deltaSpeed) {
        if (!engine.isStarted() || deltaSpeed <= 0.0) {
            return;
        }
        this.speed += deltaSpeed;
        int targetRpm = 900 + (int) Math.round(this.speed * 32.0);
        engine.setRpm(targetRpm);
    }

    public String getModel() {
        return model;
    }

    public double getSpeed() {
        return speed;
    }

    public Engine getEngine() {
        return engine;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Automobile{model='%s', speed=%.1f km/h, %s}",
                model, speed, engine);
    }
}
