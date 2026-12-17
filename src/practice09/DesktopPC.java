package practice09;

import java.util.Locale;

public class DesktopPC {
    private final int psuMaxWatts;
    private final AbstractPcPart[] parts;
    private int partCount;

    public DesktopPC(int psuMaxWatts, int maxParts) {
        this.psuMaxWatts = Math.max(100, psuMaxWatts);
        this.parts = new AbstractPcPart[Math.max(1, maxParts)];
        this.partCount = 0;
    }

    public boolean addPart(AbstractPcPart part) {
        if (part == null || partCount >= parts.length) {
            return false;
        }
        parts[partCount++] = part;
        return true;
    }

    public int getTotalPowerWatts() {
        int total = 0;
        for (int i = 0; i < partCount; i++) {
            total += parts[i].getPowerConsumptionWatts();
        }
        return total;
    }

    public boolean isPowerSupplyStableWith20PercentHeadroom() {
        double requiredWithHeadroom = getTotalPowerWatts() * 1.2;
        return psuMaxWatts >= requiredWithHeadroom;
    }

    public int getPsuMaxWatts() {
        return psuMaxWatts;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US,
                "DesktopPC{psu=%dW, load=%dW, stableWith20%%=%s, parts=[",
                psuMaxWatts, getTotalPowerWatts(), isPowerSupplyStableWith20PercentHeadroom()));
        for (int i = 0; i < partCount; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(parts[i]);
        }
        sb.append("]}");
        return sb.toString();
    }
}
