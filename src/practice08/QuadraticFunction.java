package practice08;

import java.util.Locale;

public class QuadraticFunction extends LinearFunction {
    private double a;

    public QuadraticFunction(double a, double k, double b) {
        super(k, b);
        this.a = a;
    }

    @Override
    public double evaluate(double x) {
        return a * x * x + super.evaluate(x);
    }

    public double getVertexX() {
        if (Math.abs(a) < 1e-9) {
            return 0.0;
        }
        return -k / (2.0 * a);
    }

    public double getA() {
        return a;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "f(x) = %.2fx^2 + %.2fx + %.2f (вершина x0 = %.2f)",
                a, k, b, getVertexX());
    }
}
