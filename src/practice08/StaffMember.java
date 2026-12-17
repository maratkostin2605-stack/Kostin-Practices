package practice08;

import java.util.Locale;

public class StaffMember {
    private String name;
    private double baseSalary;

    public StaffMember(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = Math.max(0.0, baseSalary);
    }

    public double calculateMonthlyPay() {
        return baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "StaffMember{name='%s', baseSalary=%.2f, totalPay=%.2f}",
                name, baseSalary, calculateMonthlyPay());
    }
}
