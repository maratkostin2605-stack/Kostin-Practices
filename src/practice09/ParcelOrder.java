package practice09;

import java.util.Locale;

public class ParcelOrder {
    private final String orderId;
    private double weightKg;
    private DeliveryAddress destination;
    private boolean shipped;

    public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
        this.orderId = (orderId == null || orderId.isBlank()) ? "ORD-000" : orderId;
        this.weightKg = Math.max(0.1, weightKg);
        if (destination == null) {
            this.destination = new DeliveryAddress("Київ", "Хрещатик", 1);
        } else {
            this.destination = new DeliveryAddress(
                    destination.getCity(), destination.getStreet(), destination.getPostOfficeNumber());
        }
        this.shipped = false;
    }

    public boolean changeDestination(DeliveryAddress newAddress) {
        if (shipped || newAddress == null || !newAddress.isValidAddress()) {
            return false;
        }
        this.destination = new DeliveryAddress(
                newAddress.getCity(), newAddress.getStreet(), newAddress.getPostOfficeNumber());
        return true;
    }

    public void markAsShipped() {
        this.shipped = true;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public DeliveryAddress getDestination() {
        return new DeliveryAddress(
                destination.getCity(), destination.getStreet(), destination.getPostOfficeNumber());
    }

    public boolean isShipped() {
        return shipped;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ParcelOrder{id='%s', weight=%.2f kg, shipped=%s, destination=%s}",
                orderId, weightKg, shipped, destination);
    }
}
