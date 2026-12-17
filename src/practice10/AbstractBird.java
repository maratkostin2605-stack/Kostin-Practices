package practice10;

public abstract class AbstractBird {
    protected final String species;
    protected double weightKg;

    public AbstractBird(String species, double weightKg) {
        this.species = (species == null || species.isBlank()) ? "Птах" : species.trim();
        this.weightKg = Math.max(0.01, weightKg);
    }

    public abstract String makeSound();

    public String getSpecies() {
        return species;
    }

    public double getWeightKg() {
        return weightKg;
    }
}
