package practice07;

public class ShopProduct {
    private int id;
    private String title;
    private double price;

    public ShopProduct(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }
}
