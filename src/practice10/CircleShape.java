package practice10;

import java.util.Locale;

public class CircleShape extends Shape2D {
    private final double radius;

    public CircleShape(double radius) {
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CircleShape{r=%.2f, area=%.2f, perimeter=%.2f}",
                radius, getArea(), getPerimeter());
    }
}
