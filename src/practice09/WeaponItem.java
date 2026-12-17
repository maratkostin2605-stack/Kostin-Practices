package practice09;

public class WeaponItem {
    private final String name;
    private final int bonusDamage;
    private int durability;

    public WeaponItem(String name, int bonusDamage, int durability) {
        this.name = (name == null || name.isBlank()) ? "Зброя" : name;
        this.bonusDamage = Math.max(0, bonusDamage);
        this.durability = Math.max(0, Math.min(100, durability));
    }

    public int useWeapon() {
        if (durability <= 0) {
            this.durability = 0;
            return 0;
        }
        int dealtBonus = bonusDamage;
        this.durability = Math.max(0, this.durability - 10);
        return dealtBonus;
    }

    public String getName() {
        return name;
    }

    public int getBonusDamage() {
        return bonusDamage;
    }

    public int getDurability() {
        return durability;
    }

    @Override
    public String toString() {
        return "WeaponItem{name='" + name + "', bonusDamage=" + bonusDamage +
                ", durability=" + durability + "}";
    }
}
