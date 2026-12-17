package practice09;

import java.util.Locale;

public final class RgbColor {
    private final int red;
    private final int green;
    private final int blue;

    public RgbColor(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    public String toHex() {
        return String.format(Locale.US, "#%02X%02X%02X", red, green, blue);
    }

    public RgbColor invert() {
        return new RgbColor(255 - red, 255 - green, 255 - blue);
    }

    public RgbColor mixWith(RgbColor other) {
        if (other == null) {
            return new RgbColor(red, green, blue);
        }
        int mixedRed = (this.red + other.red) / 2;
        int mixedGreen = (this.green + other.green) / 2;
        int mixedBlue = (this.blue + other.blue) / 2;
        return new RgbColor(mixedRed, mixedGreen, mixedBlue);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "RgbColor{r=%d, g=%d, b=%d, hex=%s}",
                red, green, blue, toHex());
    }
}
