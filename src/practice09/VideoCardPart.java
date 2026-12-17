package practice09;

import java.util.Locale;

public class VideoCardPart extends AbstractPcPart {
    private final int vramGb;
    private final int watts;

    public VideoCardPart(String model, double priceUah, int vramGb, int watts) {
        super(model, priceUah);
        this.vramGb = Math.max(1, vramGb);
        this.watts = Math.max(1, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }

    public int getVramGb() {
        return vramGb;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "VideoCardPart{vram=%d GB, %s}", vramGb, super.toString());
    }
}
