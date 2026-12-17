package practice10;

import java.util.Locale;

public class CircleRegion implements Transformable2D {
    private double x;
    private double y;
    private double radius;

    public CircleRegion(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void scale(double factor) {
        double safeFactor = Math.max(0.0, factor);
        this.radius *= safeFactor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CircleRegion(x=%.2f, y=%.2f, r=%.2f)", x, y, radius);
    }
}
