package practice08;

import java.util.Arrays;
import java.util.Locale;

public class Progression {
    protected double firstTerm;
    protected double step;

    public Progression(double firstTerm, double step) {
        this.firstTerm = firstTerm;
        this.step = step;
    }

    public double getTerm(int index) {
        return firstTerm;
    }

    public double[] generateFirstN(int n) {
        if (n <= 0) {
            return new double[0];
        }
        double[] terms = new double[n];
        for (int i = 1; i <= n; i++) {
            terms[i - 1] = getTerm(i);
        }
        return terms;
    }

    public double getFirstTerm() {
        return firstTerm;
    }

    public double getStep() {
        return step;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Progression{first=%.2f, step=%.2f, first5=%s}",
                firstTerm, step, Arrays.toString(generateFirstN(5)));
    }
}
