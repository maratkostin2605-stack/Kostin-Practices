package practice09;

public class PassengerTrain {
    private final String route;
    private final TrainCarriage[] carriages;
    private int carriageCount;

    public PassengerTrain(String route, int capacity) {
        this.route = (route == null || route.isBlank()) ? "Київ - Львів" : route.trim();
        this.carriages = new TrainCarriage[Math.max(1, capacity)];
        this.carriageCount = 0;
    }

    public boolean attachCarriage(TrainCarriage c) {
        if (c == null || carriageCount >= carriages.length) {
            return false;
        }
        carriages[carriageCount++] = c;
        return true;
    }

    public int getTotalFreeSeats() {
        int free = 0;
        for (int i = 0; i < carriageCount; i++) {
            free += carriages[i].getFreeSeats();
        }
        return free;
    }

    public boolean bookTicketsInCarriage(int carriageNumber, int seatsToBook) {
        for (int i = 0; i < carriageCount; i++) {
            if (carriages[i].getCarriageNumber() == carriageNumber) {
                return carriages[i].bookSeats(seatsToBook);
            }
        }
        return false;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Потяг '");
        sb.append(route).append("' | Вільних місць: ").append(getTotalFreeSeats())
                .append(System.lineSeparator());
        for (int i = 0; i < carriageCount; i++) {
            sb.append("  ").append(carriages[i]);
            if (i < carriageCount - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}
