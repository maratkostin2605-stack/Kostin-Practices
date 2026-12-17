package practice07;

public class CarWithEngine {
    private String brand;
    private String model;
    private Engine engine;

    public CarWithEngine(String brand, String model, Engine engine) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
    }

    public void startCar() {
        if (this.engine != null) {
            this.engine.start();
        }
        System.out.println(brand + " готовий до руху!");
    }

    public void turnOff() {
        if (this.engine != null) {
            this.engine.stop();
        }
    }

    public void printSpecs() {
        int hp = (this.engine != null) ? this.engine.getHorsePower() : 0;
        String serial = (this.engine != null) ? this.engine.getSerialNumber() : "N/A";
        boolean running = (this.engine != null) && this.engine.isRunning();
        System.out.println("Авто: " + brand + " " + model +
                " | Двигун: " + serial +
                " (" + hp + " к.с.) | Запущений: " + running);
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Engine getEngine() {
        return engine;
    }
}
