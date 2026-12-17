package practice10;

import java.util.Locale;

public class ExponentialGrowth extends DifferentiableFunction {
    private final double amplitude;
    private final double lambda;

    public ExponentialGrowth(double amplitude, double lambda) {
        this.amplitude = amplitude;
        this.lambda = lambda;
    }

    @Override
    public double f(double x) {
        return amplitude * Math.exp(lambda * x);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ExponentialGrowth(%.2f * exp(%.2fx))", amplitude, lambda);
    }
}
