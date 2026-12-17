package practice08;

public class StrengthHero extends DotaHero {
    private int strength;

    public StrengthHero(String name, int baseHp, int strength) {
        super(name, "Strength", baseHp);
        this.strength = Math.max(0, strength);
    }

    @Override
    public int getMaxHp() {
        return getBaseHp() + strength * 22;
    }

    public int getStrength() {
        return strength;
    }

    @Override
    public String toString() {
        return "StrengthHero{" + super.toString() +
                ", strength=" + strength + ", maxHp=" + getMaxHp() + "}";
    }
}
