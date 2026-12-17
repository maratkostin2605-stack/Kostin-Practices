package practice10;

public abstract class AbstractSmartAppliance {
    private final String room;
    private final String model;
    protected boolean poweredOn;

    public AbstractSmartAppliance(String room, String model, boolean poweredOn) {
        this.room = (room == null || room.isBlank()) ? "Кімната" : room.trim();
        this.model = (model == null || model.isBlank()) ? "SmartDevice" : model.trim();
        this.poweredOn = poweredOn;
    }

    public abstract double getCurrentWatts();

    public String getRoom() {
        return room;
    }

    public String getModel() {
        return model;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void setPoweredOn(boolean poweredOn) {
        this.poweredOn = poweredOn;
    }
}
