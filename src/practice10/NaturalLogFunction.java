package practice10;

import java.util.Locale;

public class NaturalLogFunction extends DifferentiableFunction {
    private final double k;

    public NaturalLogFunction(double k) {
        this.k = k;
    }

    @Override
    public double f(double x) {
        return k * Math.log(x);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "NaturalLogFunction(%.2f * ln(x))", k);
    }
}
