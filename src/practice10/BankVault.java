package practice10;

public class BankVault implements Measurable {
    private final double goldKg;

    public BankVault(double goldKg) {
        this.goldKg = Math.max(0.0, goldKg);
    }

    @Override
    public double getMeasure() {
        return goldKg;
    }
}
