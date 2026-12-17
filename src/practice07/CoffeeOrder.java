package practice07;

public class CoffeeOrder {
    private String type;
    private String size;
    private int sugarCount;
    private boolean withSyrup;
    private double finalPrice;

    public CoffeeOrder(String type, String size, int sugarCount, boolean withSyrup) {
        this.type = type;
        this.size = size;
        this.sugarCount = Math.max(0, sugarCount);
        this.withSyrup = withSyrup;
        this.finalPrice = calculatePrice();
    }

    public CoffeeOrder(String type, String size) {
        this(type, size, 0, false);
    }

    public CoffeeOrder(String type) {
        this(type, "Medium");
    }

    private double calculatePrice() {
        double basePrice;
        switch (type) {
            case "Еспресо":
                basePrice = 40.0;
                break;
            case "Капучино":
                basePrice = 55.0;
                break;
            case "Лате":
                basePrice = 60.0;
                break;
            default:
                basePrice = 40.0;
                break;
        }

        double multiplier;
        switch (size) {
            case "Small":
                multiplier = 1.0;
                break;
            case "Medium":
                multiplier = 1.3;
                break;
            case "Large":
                multiplier = 1.6;
                break;
            default:
                multiplier = 1.0;
                break;
        }

        double total = basePrice * multiplier;
        if (withSyrup) {
            total += 15.0;
        }
        return total;
    }

    public void printReceipt() {
        System.out.println("Замовлення: " + type + " | Розмір: " + size +
                " | Цукор: " + sugarCount + " | Сироп: " + withSyrup +
                " | До сплати: " + finalPrice + " грн");
    }
}
