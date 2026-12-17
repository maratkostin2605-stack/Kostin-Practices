package practice10;

public class Falcon extends AbstractBird implements FlyableUnit {
    private final double flightSpeedKmh;

    public Falcon(String species, double weightKg, double flightSpeedKmh) {
        super(species, weightKg);
        this.flightSpeedKmh = Math.max(0.0, flightSpeedKmh);
    }

    @Override
    public String makeSound() {
        return "Клік-клік";
    }

    @Override
    public double getFlightSpeedKmh() {
        return flightSpeedKmh;
    }
}
