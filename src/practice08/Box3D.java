package practice08;

import java.util.Locale;

public class Box3D extends Rectangle {
    private double depth;

    public Box3D(double width, double height, double depth) {
        super(width, height);
        this.depth = Math.max(0.0, depth);
    }

    public double getDepth() {
        return depth;
    }

    public double getVolume() {
        return super.getArea() * depth;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Box3D{%s, depth=%.2f, volume=%.2f}",
                super.toString(), depth, getVolume());
    }
}
