package practice10;

import java.util.Locale;

public class Vec2D {
    public final double x;
    public final double y;

    public Vec2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.3f, %.3f)", x, y);
    }
}
