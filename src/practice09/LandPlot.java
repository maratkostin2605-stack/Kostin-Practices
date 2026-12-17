package practice09;

import java.util.Locale;

public class LandPlot {
    private final double totalPlotAreaM2;
    private final AbstractShape[] structures;
    private int count;

    public LandPlot(double totalPlotAreaM2, int maxStructures) {
        this.totalPlotAreaM2 = Math.max(1.0, totalPlotAreaM2);
        this.structures = new AbstractShape[Math.max(1, maxStructures)];
        this.count = 0;
    }

    public double getOccupiedAreaM2() {
        double used = 0.0;
        for (int i = 0; i < count; i++) {
            used += structures[i].getArea();
        }
        return used;
    }

    public boolean addStructure(AbstractShape s) {
        if (s == null || count >= structures.length) {
            return false;
        }
        double maxAllowedArea = totalPlotAreaM2 * 0.60;
        if (getOccupiedAreaM2() + s.getArea() > maxAllowedArea + 1e-9) {
            return false;
        }
        structures[count++] = s;
        return true;
    }

    public double getFreeGreenArea() {
        return Math.max(0.0, totalPlotAreaM2 - getOccupiedAreaM2());
    }

    public double getTotalPlotAreaM2() {
        return totalPlotAreaM2;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "LandPlot{totalArea=%.2f m2, occupied=%.2f m2, freeGreen=%.2f m2, count=%d}",
                totalPlotAreaM2, getOccupiedAreaM2(), getFreeGreenArea(), count);
    }
}
