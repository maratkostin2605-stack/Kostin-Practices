package practice10;

import java.util.Locale;

public class RectangleShape extends Shape2D {
    private final double a;
    private final double b;

    public RectangleShape(double a, double b) {
        this.a = Math.max(0.0, a);
        this.b = Math.max(0.0, b);
    }

    @Override
    public double getArea() {
        return a * b;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * (a + b);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "RectangleShape{a=%.2f, b=%.2f, area=%.2f, perimeter=%.2f}",
                a, b, getArea(), getPerimeter());
    }
}
