package practice10;

public class HypotenuseOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return Math.hypot(a, b);
    }
}
