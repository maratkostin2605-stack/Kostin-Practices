package practice08;

import java.util.Arrays;
import java.util.Locale;

public class ArithmeticProgression extends Progression {
    public ArithmeticProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        if (n <= 0) {
            return 0.0;
        }
        return firstTerm + (n - 1) * step;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ArithmeticProgression[a_n = %.2f + (n - 1) * %.2f] | Перші 5: %s",
                firstTerm, step, Arrays.toString(generateFirstN(5)));
    }
}
