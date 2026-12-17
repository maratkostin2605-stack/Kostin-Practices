package practice07;

public class Employee {
    private int id;
    private String fullName;
    private String position;
    private double monthlySalary;

    public Employee(int id, String fullName, String position, double monthlySalary) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.monthlySalary = (monthlySalary < 0) ? 0.0 : monthlySalary;
    }

    public void raiseSalary(double percent) {
        if (percent > 0) {
            this.monthlySalary += this.monthlySalary * percent / 100.0;
        }
    }

    public double getAnnualSalary() {
        return 12 * monthlySalary;
    }

    public void printBadge() {
        System.out.println("#" + id + " | " + fullName + " | " + position +
                " | Місячна: " + monthlySalary + " грн | Річна: " + getAnnualSalary() + " грн");
    }
}
