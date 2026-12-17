package practice09;

import java.util.Locale;

public class Cylinder3D extends Solid3D {
    private final double radius;
    private final double height;

    public Cylinder3D(String materialName, double densityKgPerM3, double radius, double height) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2.0 * Math.PI * radius * (radius + height);
    }

    public double getRadius() {
        return radius;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Cylinder3D{r=%.2f, h=%.2f, %s}",
                radius, height, super.toString());
    }
}
