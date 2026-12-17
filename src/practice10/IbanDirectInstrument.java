package practice10;

public class IbanDirectInstrument extends PaymentInstrument {
    public IbanDirectInstrument(String payerName) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        return amount <= 50_000.0 ? 0.0 : amount * 0.005;
    }
}
