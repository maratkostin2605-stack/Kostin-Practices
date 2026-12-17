package practice08;

import java.util.Locale;

public class Ticket {
    private String eventName;
    private double basePrice;

    public Ticket(String eventName, double basePrice) {
        this.eventName = eventName;
        this.basePrice = Math.max(0.0, basePrice);
    }

    public double getFinalPrice() {
        return basePrice;
    }

    public String getEventName() {
        return eventName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Ticket{event='%s', basePrice=%.2f, finalPrice=%.2f}",
                eventName, basePrice, getFinalPrice());
    }
}
