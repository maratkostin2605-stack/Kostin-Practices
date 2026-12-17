package practice09;

import java.util.Locale;

public class ClosedInterval {
    private double start;
    private double end;

    public ClosedInterval(double start, double end) {
        resize(start, end);
    }

    public void resize(double newStart, double newEnd) {
        if (newStart > newEnd) {
            this.start = newEnd;
            this.end = newStart;
        } else {
            this.start = newStart;
            this.end = newEnd;
        }
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    public double getLength() {
        return end - start;
    }

    public double getMidpoint() {
        return (start + end) / 2.0;
    }

    public boolean overlaps(ClosedInterval other) {
        if (other == null) {
            return false;
        }
        return this.start <= other.end && other.start <= this.end;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%.2f; %.2f] (центр: %.2f, довжина: %.2f)",
                start, end, getMidpoint(), getLength());
    }
}
