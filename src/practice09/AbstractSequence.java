package practice09;

import java.util.Locale;

public abstract class AbstractSequence {
    private final String title;

    public AbstractSequence(String title) {
        this.title = (title == null || title.isBlank()) ? "Послідовність" : title.trim();
    }

    public abstract double getTerm(int index);

    public double sumFirstN(int n) {
        if (n <= 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 1; i <= n; i++) {
            sum += getTerm(i);
        }
        return sum;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "AbstractSequence{title='%s', sumFirst5=%.4f}",
                title, sumFirstN(5));
    }
}
