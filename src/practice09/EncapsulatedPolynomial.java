package practice09;

import java.util.Arrays;
import java.util.Locale;

public class EncapsulatedPolynomial {
    private final double[] coeffs;

    public EncapsulatedPolynomial(double[] coeffs) {
        if (coeffs == null || coeffs.length == 0) {
            this.coeffs = new double[]{0.0};
        } else {
            this.coeffs = Arrays.copyOf(coeffs, coeffs.length);
        }
    }

    public int getDegree() {
        return coeffs.length - 1;
    }

    public double getCoefficient(int power) {
        if (power < 0 || power >= coeffs.length) {
            return 0.0;
        }
        return coeffs[power];
    }

    public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("P(x) = ");
        boolean firstTerm = true;
        for (int i = 0; i < coeffs.length; i++) {
            double c = coeffs[i];
            if (Math.abs(c) < 1e-9 && coeffs.length > 1) {
                continue;
            }
            if (!firstTerm) {
                sb.append(c >= 0 ? " + " : " - ");
            } else if (c < 0) {
                sb.append("-");
            }
            double absVal = Math.abs(c);
            if (i == 0) {
                sb.append(String.format(Locale.US, "%.2f", absVal));
            } else if (i == 1) {
                sb.append(String.format(Locale.US, "%.2fx", absVal));
            } else {
                sb.append(String.format(Locale.US, "%.2fx^%d", absVal, i));
            }
            firstTerm = false;
        }
        if (firstTerm) {
            sb.append("0.00");
        }
        return sb.toString();
    }
}
