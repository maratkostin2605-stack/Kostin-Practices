package practice08;

import java.util.Locale;

public class LatteWithAddons extends Coffee {
    private String milkType;
    private int syrupPumps;

    public LatteWithAddons(String roastType, int volumeMl, double basePrice,
                           String milkType, int syrupPumps) {
        super(roastType, volumeMl, basePrice);
        this.milkType = milkType;
        this.syrupPumps = Math.max(0, syrupPumps);
    }

    @Override
    public int calculateCalories() {
        int milkCalories = "рослинне".equalsIgnoreCase(milkType) ? 95 : 130;
        return super.calculateCalories() + milkCalories + syrupPumps * 25;
    }

    @Override
    public double calculatePrice() {
        double milkAddon = "рослинне".equalsIgnoreCase(milkType) ? 20.0 : 0.0;
        return super.calculatePrice() + milkAddon + syrupPumps * 12.0;
    }

    public String getMilkType() {
        return milkType;
    }

    public int getSyrupPumps() {
        return syrupPumps;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Чек: Лате (%s, молоко: %s, сироп: %d шт., %d мл) | Ккал: %d | Разом: %.2f грн",
                getRoastType(), milkType, syrupPumps, getVolumeMl(), calculateCalories(), calculatePrice());
    }
}
