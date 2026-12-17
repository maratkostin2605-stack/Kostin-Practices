package practice08;

import java.util.Arrays;
import java.util.Locale;

public class GeometricProgression extends Progression {
    public GeometricProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        if (n <= 0) {
            return 0.0;
        }
        return firstTerm * Math.pow(step, n - 1);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "GeometricProgression[b_n = %.2f * %.2f^(n - 1)] | Перші 5: %s",
                firstTerm, step, Arrays.toString(generateFirstN(5)));
    }
}
