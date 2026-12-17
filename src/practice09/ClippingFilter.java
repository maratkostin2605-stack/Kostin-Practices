package practice09;

import java.util.Locale;

public class ClippingFilter extends AbstractFilter {
    private final double threshold;

    public ClippingFilter(double threshold) {
        super("Обмежувач амплітуди");
        this.threshold = Math.max(0.0, threshold);
    }

    @Override
    public double processSample(double x) {
        return Math.max(-threshold, Math.min(threshold, x));
    }

    public double getThreshold() {
        return threshold;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ClippingFilter{threshold=%.2f}", threshold);
    }
}
