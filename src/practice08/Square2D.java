package practice08;

import java.util.Locale;

public class Square2D extends Segment1D {
    public Square2D(double side) {
        super(side);
    }

    public double getPerimeter() {
        return 4.0 * length;
    }

    public double getArea() {
        return length * length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Square2D{%s, perimeter=%.2f, area=%.2f}",
                super.toString(), getPerimeter(), getArea());
    }
}
