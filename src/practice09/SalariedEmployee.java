package practice09;

import java.util.Locale;

public class SalariedEmployee extends AbstractEmployee {
    private double monthlySalary;
    private double bonus;

    public SalariedEmployee(int id, String name, double monthlySalary, double bonus) {
        super(id, name, 0.195);
        this.monthlySalary = Math.max(0.0, monthlySalary);
        this.bonus = Math.max(0.0, bonus);
    }

    @Override
    public double calculateGrossSalary() {
        return monthlySalary + bonus;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "SalariedEmployee{%s, base=%.2f, bonus=%.2f}",
                super.toString(), monthlySalary, bonus);
    }
}
