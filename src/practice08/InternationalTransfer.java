package practice08;

import java.util.Locale;

public class InternationalTransfer extends StandardTransfer {
    private static final double SWIFT_FEE = 15.0;
    private String countryCode;

    public InternationalTransfer(double amount, String countryCode) {
        super(amount);
        this.countryCode = countryCode;
    }

    @Override
    public double getFee() {
        return super.getFee() * 2.0 + SWIFT_FEE;
    }

    public String getCountryCode() {
        return countryCode;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "InternationalTransfer{country='%s', amount=%.2f, fee=%.2f, total=%.2f}",
                countryCode, amount, getFee(), getTotalWithFee());
    }
}
