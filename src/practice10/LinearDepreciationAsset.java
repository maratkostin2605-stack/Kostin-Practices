package practice10;

public class LinearDepreciationAsset extends IndustrialAsset {
    public LinearDepreciationAsset(String name, double initialCost, int usefulLifeYears) {
        super(name, initialCost, usefulLifeYears);
    }

    @Override
    public double getBookValueAfterYears(int years) {
        int clampedYears = Math.max(0, Math.min(usefulLifeYears, years));
        return initialCost * (1.0 - (double) clampedYears / usefulLifeYears);
    }
}
