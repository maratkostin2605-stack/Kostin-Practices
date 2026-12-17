package practice08;

import java.util.Locale;

public class Cube3D extends Square2D {
    public Cube3D(double edge) {
        super(edge);
    }

    @Override
    public double getArea() {
        return 6.0 * super.getArea();
    }

    public double getVolume() {
        return length * length * length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Cube3D{%s, surfaceArea=%.2f, volume=%.2f}",
                super.toString(), getArea(), getVolume());
    }
}
