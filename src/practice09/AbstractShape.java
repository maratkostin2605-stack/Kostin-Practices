package practice09;

import java.util.Locale;

public abstract class AbstractShape {
    private String color;

    public AbstractShape(String color) {
        this.color = (color == null || color.isBlank()) ? "Білий" : color.trim();
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return String.format(Locale.US, "color='%s', area=%.2f, perimeter=%.2f",
                color, getArea(), getPerimeter());
    }
}
