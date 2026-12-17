package practice10;

public class VectorMathOverload {
    public double norm(double x) {
        return Math.abs(x);
    }

    public double norm(double x, double y) {
        return Math.hypot(x, y);
    }

    public double norm(double[] v) {
        if (v == null || v.length == 0) {
            return 0.0;
        }
        double sumSq = 0.0;
        for (double element : v) {
            sumSq += element * element;
        }
        return Math.sqrt(sumSq);
    }
}
