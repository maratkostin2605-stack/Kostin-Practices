package practice09;

import java.util.Locale;

public class SquareNumbersSequence extends AbstractSequence {
    public SquareNumbersSequence() {
        super("Послідовність квадратів (a_n = n^2)");
    }

    @Override
    public double getTerm(int index) {
        if (index <= 0) {
            return 0.0;
        }
        return (double) index * index;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "SquareNumbersSequence{%s, sumFirst5=%.1f}",
                getTitle(), sumFirstN(5));
    }
}
