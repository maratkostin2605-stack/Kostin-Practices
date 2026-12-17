package practice07;

public class Box {
    private double width;
    private double height;
    private double depth;
    private String material;

    public Box(double width, double height, double depth, String material) {
        this.width = (width < 0) ? 0.0 : width;
        this.height = (height < 0) ? 0.0 : height;
        this.depth = (depth < 0) ? 0.0 : depth;
        this.material = material;
    }

    public Box(double size, String material) {
        this(size, size, size, material);
    }

    public Box(Box other) {
        this(other.width, other.height, other.depth, other.material);
    }

    public double getVolume() {
        return width * height * depth;
    }

    public double getSurfaceArea() {
        return 2 * (width * height + width * depth + height * depth);
    }

    public void printBox() {
        System.out.println("Коробка [" + material + "]: " +
                width + "x" + height + "x" + depth +
                " | Об'єм: " + getVolume() +
                " | Площа поверхні: " + getSurfaceArea());
    }
}
