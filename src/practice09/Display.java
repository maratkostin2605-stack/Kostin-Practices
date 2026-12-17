package practice09;

import java.util.Locale;

public class Display {
    private double diagonalInches;
    private int brightnessPercent;

    public Display(double diagonalInches, int brightnessPercent) {
        this.diagonalInches = Math.max(1.0, diagonalInches);
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public void setBrightnessPercent(int brightnessPercent) {
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public double getDiagonalInches() {
        return diagonalInches;
    }

    public int getBrightnessPercent() {
        return brightnessPercent;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Display{%.1f\", brightness=%d%%}",
                diagonalInches, brightnessPercent);
    }
}
