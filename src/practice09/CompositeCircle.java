package practice09;

import java.util.Locale;

public class CompositeCircle {
    private final Point2D center;
    private double radius;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        this.radius = Math.max(0.0, radius);
    }

    public boolean containsPoint(Point2D p) {
        if (p == null) {
            return false;
        }
        return center.distanceTo(p) <= radius;
    }

    public Point2D getCenter() {
        return new Point2D(center.getX(), center.getY());
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CompositeCircle{center=%s, radius=%.2f}", center, radius);
    }
}
