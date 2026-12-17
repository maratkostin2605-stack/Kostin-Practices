package practice08;

import java.util.Locale;

public class SalesPerson extends StaffMember {
    private double salesVolume;
    private double commissionRate;

    public SalesPerson(String name, double baseSalary, double salesVolume, double commissionRate) {
        super(name, baseSalary);
        this.salesVolume = Math.max(0.0, salesVolume);
        this.commissionRate = Math.max(0.0, commissionRate);
    }

    @Override
    public double calculateMonthlyPay() {
        return super.calculateMonthlyPay() + salesVolume * (commissionRate / 100.0);
    }

    public double getSalesVolume() {
        return salesVolume;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "SalesPerson{%s, salesVolume=%.2f, commissionRate=%.2f%%, totalPay=%.2f}",
                super.toString(), salesVolume, commissionRate, calculateMonthlyPay());
    }
}
