package practice08;

import java.util.Locale;

public class Manager extends StaffMember {
    private double teamBonus;

    public Manager(String name, double baseSalary, double teamBonus) {
        super(name, baseSalary);
        this.teamBonus = Math.max(0.0, teamBonus);
    }

    @Override
    public double calculateMonthlyPay() {
        return super.calculateMonthlyPay() + teamBonus;
    }

    public double getTeamBonus() {
        return teamBonus;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Manager{%s, teamBonus=%.2f, totalPay=%.2f}",
                super.toString(), teamBonus, calculateMonthlyPay());
    }
}
