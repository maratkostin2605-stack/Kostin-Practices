package practice10;

public abstract class PaymentInstrument {
    private final String payerName;

    public PaymentInstrument(String payerName) {
        this.payerName = (payerName == null || payerName.isBlank()) ? "Платник" : payerName.trim();
    }

    public abstract double calculateFee(double amount);

    public double processPayment(double amount) {
        double safeAmount = Math.max(0.0, amount);
        return safeAmount + calculateFee(safeAmount);
    }

    public String getPayerName() {
        return payerName;
    }
}
