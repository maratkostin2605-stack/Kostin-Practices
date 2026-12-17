package practice09;

import java.util.Locale;

public class HourlyContractor extends AbstractEmployee {
    private int hoursWorked;
    private double hourlyRate;

    public HourlyContractor(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name, 0.195);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0.0, hourlyRate);
    }

    @Override
    public double calculateGrossSalary() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        int regularHours = 160;
        int overtimeHours = hoursWorked - 160;
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "HourlyContractor{%s, hours=%d, rate=%.2f}",
                super.toString(), hoursWorked, hourlyRate);
    }
}
