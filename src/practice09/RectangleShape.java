package practice09;

import java.util.Locale;

public class RectangleShape extends AbstractShape {
    private final double width;
    private final double height;

    public RectangleShape(String color, double width, double height) {
        super(color);
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * (width + height);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "RectangleShape{w=%.2f, h=%.2f, %s}",
                width, height, super.toString());
    }
}
