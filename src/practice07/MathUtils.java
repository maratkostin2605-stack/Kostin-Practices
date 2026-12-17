package practice07;

public class MathUtils {
    public static final double PI = 3.1415926535;
    public static final double E = 2.7182818284;

    private MathUtils() {
    }

    public static long factorial(int n) {
        if (n < 0) {
            return 0L;
        }
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static double power(double base, int exp) {
        if (exp == 0) {
            return 1.0;
        }
        int absExp = Math.abs(exp);
        double result = 1.0;
        for (int i = 0; i < absExp; i++) {
            result *= base;
        }
        return exp < 0 ? 1.0 / result : result;
    }

    public static int gcd(int a, int b) {
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    public static int clamp(int val, int min, int max) {
        if (min > max) {
            int temp = min;
            min = max;
            max = temp;
        }
        if (val < min) {
            return min;
        }
        if (val > max) {
            return max;
        }
        return val;
    }
}
