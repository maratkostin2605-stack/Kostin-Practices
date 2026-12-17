package practice09;

import java.util.Locale;

public class ProcessorPart extends AbstractPcPart {
    private final int cores;
    private final int watts;

    public ProcessorPart(String model, double priceUah, int cores, int watts) {
        super(model, priceUah);
        this.cores = Math.max(1, cores);
        this.watts = Math.max(1, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }

    public int getCores() {
        return cores;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ProcessorPart{cores=%d, %s}", cores, super.toString());
    }
}
