package practice09;

import java.util.Locale;

public class AmplifierFilter extends AbstractFilter {
    private final double gain;

    public AmplifierFilter(double gain) {
        super("Підсилювач");
        this.gain = gain;
    }

    @Override
    public double processSample(double x) {
        return x * gain;
    }

    public double getGain() {
        return gain;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "AmplifierFilter{gain=%.2f}", gain);
    }
}
