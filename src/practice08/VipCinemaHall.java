package practice08;

import java.util.Locale;

public class VipCinemaHall extends CinemaHall {
    private double complimentaryBarCost;

    public VipCinemaHall(String hallName, int rows, int cols,
                         double baseTicketPrice, double complimentaryBarCost) {
        super(hallName, rows, cols, baseTicketPrice);
        this.complimentaryBarCost = Math.max(0.0, complimentaryBarCost);
    }

    @Override
    public double calculateRevenue() {
        double revenue = super.calculateRevenue();
        if (seats != null && seats.length > 0) {
            int lastRowIndex = seats.length - 1;
            int lastRowOccupied = 0;
            for (boolean occupied : seats[lastRowIndex]) {
                if (occupied) {
                    lastRowOccupied++;
                }
            }
            revenue += lastRowOccupied * complimentaryBarCost;
        }
        return revenue;
    }

    public double getComplimentaryBarCost() {
        return complimentaryBarCost;
    }

    @Override
    public String toString() {
        return super.toString() + System.lineSeparator() +
                String.format(Locale.US, "VIP-доплата за бар в останньому ряду: %.2f грн", complimentaryBarCost);
    }
}
