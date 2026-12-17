package practice07;

public class AreaCalculator {
    public double calculateArea(double side) {
        return side * side;
    }

    public double calculateArea(double width, double height) {
        return width * height;
    }

    public double calculateArea(double radius, boolean isCircle) {
        if (!isCircle) {
            return 0.0;
        }
        return Math.PI * radius * radius;
    }

    public double calculateArea(double a, double b, double c) {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double calculateArea(double base1, double base2, double height, boolean isTrapezoid) {
        if (!isTrapezoid) {
            return 0.0;
        }
        return ((base1 + base2) / 2.0) * height;
    }
}
