package practice10;

import java.util.Locale;

public class BoundingBox implements Transformable2D {
    private double x;
    private double y;
    private double width;
    private double height;

    public BoundingBox(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    @Override
    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void scale(double factor) {
        double safeFactor = Math.max(0.0, factor);
        this.width *= safeFactor;
        this.height *= safeFactor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "BoundingBox(x=%.2f, y=%.2f, w=%.2f, h=%.2f)", x, y, width, height);
    }
}
