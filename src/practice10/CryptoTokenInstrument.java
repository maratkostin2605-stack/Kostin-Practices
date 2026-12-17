package practice10;

public class CryptoTokenInstrument extends PaymentInstrument {
    private final double gasFeeUah;

    public CryptoTokenInstrument(String payerName, double gasFeeUah) {
        super(payerName);
        this.gasFeeUah = Math.max(0.0, gasFeeUah);
    }

    @Override
    public double calculateFee(double amount) {
        return gasFeeUah;
    }
}
