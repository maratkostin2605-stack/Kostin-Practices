package practice10;

public class DecliningBalanceAsset extends IndustrialAsset {
    private final double rate;

    public DecliningBalanceAsset(String name, double initialCost, int usefulLifeYears, double rate) {
        super(name, initialCost, usefulLifeYears);
        this.rate = Math.max(0.0, Math.min(0.99, rate));
    }

    @Override
    public double getBookValueAfterYears(int years) {
        int safeYears = Math.max(0, years);
        return initialCost * Math.pow(1.0 - rate, safeYears);
    }
}
