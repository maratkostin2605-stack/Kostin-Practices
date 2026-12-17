package practice09;

import java.util.Locale;

public class HarmonicSequence extends AbstractSequence {
    public HarmonicSequence() {
        super("Гармонічна послідовність (a_n = 1/n)");
    }

    @Override
    public double getTerm(int index) {
        if (index <= 0) {
            return 0.0;
        }
        return 1.0 / index;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "HarmonicSequence{%s, sumFirst5=%.4f}",
                getTitle(), sumFirstN(5));
    }
}
