package practice08;

public class MotorCar extends BaseVehicle {
    private int horsePower;
    private int doorsCount;

    public MotorCar(String brand, int year, int horsePower, int doorsCount) {
        super(brand, year);
        this.horsePower = Math.max(0, horsePower);
        this.doorsCount = Math.max(1, doorsCount);
    }

    public int getHorsePower() {
        return horsePower;
    }

    public int getDoorsCount() {
        return doorsCount;
    }

    @Override
    public String toString() {
        return "MotorCar{" + super.toString() +
                ", horsePower=" + horsePower + ", doors=" + doorsCount + "}";
    }
}
