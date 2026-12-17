package practice09;

import java.util.Locale;

public abstract class AbstractEmployee {
    private final int id;
    private final String name;
    protected double taxRate;

    public AbstractEmployee(int id, String name, double taxRate) {
        this.id = id;
        this.name = (name == null || name.isBlank()) ? "Співробітник" : name.trim();
        this.taxRate = Math.max(0.0, Math.min(0.9, taxRate));
    }

    public abstract double calculateGrossSalary();

    public final double calculateNetSalary() {
        return calculateGrossSalary() * (1.0 - taxRate);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "id=%d, name='%s', gross=%.2f, net=%.2f",
                id, name, calculateGrossSalary(), calculateNetSalary());
    }
}
