package practice08;

import java.util.Locale;

public class CinemaHall {
    private String hallName;
    protected boolean[][] seats;
    protected double baseTicketPrice;

    public CinemaHall(String hallName, int rows, int cols, double baseTicketPrice) {
        this.hallName = hallName;
        this.seats = new boolean[Math.max(1, rows)][Math.max(1, cols)];
        this.baseTicketPrice = Math.max(0.0, baseTicketPrice);
    }

    public boolean bookSeat(int row, int col) {
        if (seats == null || row < 0 || row >= seats.length || col < 0 || col >= seats[row].length) {
            return false;
        }
        if (seats[row][col]) {
            return false;
        }
        seats[row][col] = true;
        return true;
    }

    public int getOccupiedCount() {
        if (seats == null) {
            return 0;
        }
        int count = 0;
        for (boolean[] row : seats) {
            if (row != null) {
                for (boolean occupied : row) {
                    if (occupied) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public double calculateRevenue() {
        return getOccupiedCount() * baseTicketPrice;
    }

    public String getHallName() {
        return hallName;
    }

    public double getBaseTicketPrice() {
        return baseTicketPrice;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Зал '%s' | Зайнято: %d | Виручка: %.2f грн%n",
                hallName, getOccupiedCount(), calculateRevenue()));
        for (int r = 0; r < seats.length; r++) {
            sb.append("Ряд ").append(r + 1).append(": ");
            for (int c = 0; c < seats[r].length; c++) {
                sb.append(seats[r][c] ? "[X]" : "[O]");
                if (c < seats[r].length - 1) {
                    sb.append(" ");
                }
            }
            if (r < seats.length - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}
