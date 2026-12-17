package practice09;

import java.util.Locale;

public class LinearEquation {
    private final double a;
    private final double b;
    private final double c;

    public LinearEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean isSatisfiedBy(double x, double y) {
        double leftSide = a * x + b * y;
        return Math.abs(leftSide - c) <= 1e-6;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%.2fx + %.2fy = %.2f", a, b, c);
    }
}
