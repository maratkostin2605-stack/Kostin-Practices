package practice08;

import java.util.Locale;

public class LinearFunction {
    protected double k;
    protected double b;

    public LinearFunction(double k, double b) {
        this.k = k;
        this.b = b;
    }

    public double evaluate(double x) {
        return k * x + b;
    }

    public double getK() {
        return k;
    }

    public double getB() {
        return b;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "f(x) = %.2fx + %.2f", k, b);
    }
}
