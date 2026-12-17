package practice08;

public class Smartphone extends Gadget {
    private int memoryGb;
    private boolean has5G;

    public Smartphone(String brand, double price, int memoryGb, boolean has5G) {
        super(brand, price);
        this.memoryGb = Math.max(1, memoryGb);
        this.has5G = has5G;
    }

    public Smartphone(String brand, double price, int memoryGb) {
        this(brand, price, memoryGb, true);
    }

    public Smartphone(String brand) {
        this(brand, 9999.0, 128, false);
    }

    public int getMemoryGb() {
        return memoryGb;
    }

    public boolean isHas5G() {
        return has5G;
    }

    @Override
    public String toString() {
        return "Smartphone{" + super.toString() +
                ", memoryGb=" + memoryGb + ", has5G=" + has5G + "}";
    }
}
