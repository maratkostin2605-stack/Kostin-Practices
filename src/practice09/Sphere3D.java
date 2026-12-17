package practice09;

import java.util.Locale;

public class Sphere3D extends Solid3D {
    private final double radius;

    public Sphere3D(String materialName, double densityKgPerM3, double radius) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    @Override
    public double getSurfaceArea() {
        return 4.0 * Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Sphere3D{r=%.2f, %s}", radius, super.toString());
    }
}
