package practice08;

import java.util.Locale;

public class Segment1D {
    protected double length;

    public Segment1D(double length) {
        this.length = Math.max(0.0, length);
    }

    public double getLength() {
        return length;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Segment1D{length=%.2f}", length);
    }
}
