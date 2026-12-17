package practice10;

public abstract class IndustrialAsset {
    private final String name;
    protected final double initialCost;
    protected final int usefulLifeYears;

    public IndustrialAsset(String name, double initialCost, int usefulLifeYears) {
        this.name = (name == null || name.isBlank()) ? "Обладнання" : name.trim();
        this.initialCost = Math.max(0.0, initialCost);
        this.usefulLifeYears = Math.max(1, usefulLifeYears);
    }

    public abstract double getBookValueAfterYears(int years);

    public String getName() {
        return name;
    }
}
