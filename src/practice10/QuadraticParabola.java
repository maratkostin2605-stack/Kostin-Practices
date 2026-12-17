package practice10;

import java.util.Locale;

public class QuadraticParabola extends DifferentiableFunction {
    private final double a;
    private final double b;
    private final double c;

    public QuadraticParabola(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double f(double x) {
        return a * x * x + b * x + c;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "QuadraticParabola(%.2fx^2 + %.2fx + %.2f)", a, b, c);
    }
}
