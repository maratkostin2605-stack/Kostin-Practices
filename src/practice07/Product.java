package practice07;

public class Product {
    private String name;
    private double price;
    private int quantity;
    private String category;

    public Product(String name, double price, int quantity, String category) {
        this.name = name;
        this.price = (price < 0) ? 0.0 : price;
        this.quantity = (quantity < 0) ? 0 : quantity;
        this.category = category;
    }

    public double getTotalValue() {
        return price * quantity;
    }

    public void applyDiscount(double percent) {
        if (percent >= 0 && percent <= 100) {
            this.price = this.price - (this.price * percent / 100.0);
        }
    }

    public void printProduct() {
        System.out.println("Товар: " + name + " | Категорія: " + category +
                " | Ціна: " + price + " грн | К-сть: " + quantity +
                " | Сума партії: " + getTotalValue() + " грн");
    }
}
