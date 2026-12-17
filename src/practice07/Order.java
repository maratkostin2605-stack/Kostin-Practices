package practice07;

public class Order {
    private Customer customer;
    private ShopProduct[] items;
    private int itemCount;

    public Order(Customer customer, int maxItems) {
        this.customer = customer;
        this.items = new ShopProduct[Math.max(0, maxItems)];
        this.itemCount = 0;
    }

    public void addProduct(ShopProduct p) {
        if (p == null || itemCount >= items.length) {
            return;
        }
        items[itemCount++] = p;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            if (items[i] != null) {
                total += items[i].getPrice();
            }
        }
        return total;
    }

    public boolean checkout() {
        double total = calculateTotal();
        if (customer != null && customer.pay(total)) {
            System.out.println("Чек сформовано. Клієнт: " + customer.getName() +
                    " | Товарів: " + itemCount +
                    " | Сума: " + total +
                    " | Залишок: " + customer.getWalletBalance());
            return true;
        }
        String customerName = (customer != null) ? customer.getName() : "Невідомий";
        System.out.println("Відмова в оплаті для " + customerName + ": недостатньо коштів.");
        return false;
    }
}
