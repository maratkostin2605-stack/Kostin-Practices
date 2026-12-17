package practice10;

import java.util.Locale;

public class EquilateralTriangleShape extends Shape2D {
    private final double side;

    public EquilateralTriangleShape(double side) {
        this.side = Math.max(0.0, side);
    }

    @Override
    public double getArea() {
        return (Math.sqrt(3.0) / 4.0) * side * side;
    }

    @Override
    public double getPerimeter() {
        return 3.0 * side;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "EquilateralTriangleShape{a=%.2f, area=%.2f, perimeter=%.2f}",
                side, getArea(), getPerimeter());
    }
}
