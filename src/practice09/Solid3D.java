package practice09;

import java.util.Locale;

public abstract class Solid3D {
    private final String materialName;
    private final double densityKgPerM3;

    public Solid3D(String materialName, double densityKgPerM3) {
        this.materialName = (materialName == null || materialName.isBlank()) ? "Матеріал" : materialName.trim();
        this.densityKgPerM3 = Math.max(0.0, densityKgPerM3);
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();

    public final double getMassKg() {
        return densityKgPerM3 * getVolume();
    }

    public String getMaterialName() {
        return materialName;
    }

    public double getDensityKgPerM3() {
        return densityKgPerM3;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "material='%s', density=%.1f kg/m3, V=%.4f, S=%.4f, mass=%.4f kg",
                materialName, densityKgPerM3, getVolume(), getSurfaceArea(), getMassKg());
    }
}
