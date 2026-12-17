package practice09;

import java.util.Locale;

public class CircleShape extends AbstractShape {
    private final double radius;

    public CircleShape(String color, double radius) {
        super(color);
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

    public double getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CircleShape{radius=%.2f, %s}", radius, super.toString());
    }
}
