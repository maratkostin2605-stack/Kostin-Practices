package practice09;

public class TrainCarriage {
    private final int carriageNumber;
    private final String type;
    private final int totalSeats;
    private int occupiedSeats;

    public TrainCarriage(int carriageNumber, String type, int totalSeats, int occupiedSeats) {
        this.carriageNumber = Math.max(1, carriageNumber);
        this.type = (type == null || type.isBlank()) ? "Купе" : type.trim();
        this.totalSeats = Math.max(1, totalSeats);
        this.occupiedSeats = Math.max(0, Math.min(this.totalSeats, occupiedSeats));
    }

    public int getFreeSeats() {
        return Math.max(0, totalSeats - occupiedSeats);
    }

    public boolean bookSeats(int count) {
        if (count <= 0 || getFreeSeats() < count) {
            return false;
        }
        this.occupiedSeats += count;
        return true;
    }

    public int getCarriageNumber() {
        return carriageNumber;
    }

    public String getType() {
        return type;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getOccupiedSeats() {
        return occupiedSeats;
    }

    @Override
    public String toString() {
        return "Вагон №" + carriageNumber + " (" + type + "): зайнято " +
                occupiedSeats + "/" + totalSeats + " (вільно " + getFreeSeats() + ")";
    }
}
