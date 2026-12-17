package practice10;

public class EmperorPenguin extends AbstractBird implements SwimmingUnit {
    private final double diveDepthMeters;

    public EmperorPenguin(String species, double weightKg, double diveDepthMeters) {
        super(species, weightKg);
        this.diveDepthMeters = Math.max(0.0, diveDepthMeters);
    }

    @Override
    public String makeSound() {
        return "Крик пінгвіна";
    }

    @Override
    public double getDiveDepthMeters() {
        return diveDepthMeters;
    }
}
