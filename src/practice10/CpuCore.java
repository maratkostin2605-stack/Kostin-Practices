package practice10;

public class CpuCore implements Measurable {
    private final double clockGhz;

    public CpuCore(double clockGhz) {
        this.clockGhz = Math.max(0.0, clockGhz);
    }

    @Override
    public double getMeasure() {
        return clockGhz;
    }
}
