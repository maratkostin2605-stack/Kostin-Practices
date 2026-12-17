package practice07;

public class Car {
    private String brand;
    private String model;
    private int year;
    private double mileage;
    private boolean engineStarted;

    // Повний конструктор
    public Car(String brand, String model, int year, double mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = (mileage < 0) ? 0.0 : mileage;
        this.engineStarted = false;
    }

    // Конструктор для нового авто (пробіг 0.0)
    public Car(String brand, String model, int year) {
        this(brand, model, year, 0.0);
    }

    // Конструктор без параметрів
    public Car() {
        this("Unknown", "Standard", 2024);
    }

    public void startEngine() {
        this.engineStarted = true;
        System.out.println(brand + " " + model + ": двигун запущено.");
    }

    public void stopEngine() {
        this.engineStarted = false;
        System.out.println(brand + " " + model + ": двигун зупинено.");
    }

    public void drive(double distance) {
        if (!engineStarted) {
            System.out.println("Спершу заведіть двигун!");
        } else if (distance > 0) {
            this.mileage += distance;
            System.out.println("Проїхали " + distance + " км. Поточний пробіг: " + mileage + " км.");
        }
    }

    public void printInfo() {
        System.out.println(brand + " " + model + " (" + year + "), пробіг: " + mileage + " км, двигун запущено: " + engineStarted);
    }
}
