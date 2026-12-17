package practice07;

public class FleetCar {
    private static int totalCars = 0;
    private static double totalCompanyMileage = 0.0;

    private String vinCode;
    private double currentMileage;

    public FleetCar(String vinCode, double initialMileage) {
        this.vinCode = vinCode;
        this.currentMileage = Math.max(0.0, initialMileage);
        totalCars++;
        totalCompanyMileage += this.currentMileage;
    }

    public void addTrip(double km) {
        if (km > 0) {
            this.currentMileage += km;
            totalCompanyMileage += km;
        }
    }

    public static void printFleetSummary() {
        System.out.println("Усього авто в парку: " + totalCars +
                " | Сумарний пробіг парку: " + totalCompanyMileage + " км");
    }

    public String getVinCode() {
        return vinCode;
    }

    public double getCurrentMileage() {
        return currentMileage;
    }
}
