package practice08;

public class DotaHero {
    private String name;
    private String primaryAttribute;
    private int baseHp;

    public DotaHero(String name, String primaryAttribute, int baseHp) {
        this.name = name;
        this.primaryAttribute = primaryAttribute;
        this.baseHp = Math.max(0, baseHp);
    }

    public int getMaxHp() {
        return baseHp;
    }

    public String getName() {
        return name;
    }

    public String getPrimaryAttribute() {
        return primaryAttribute;
    }

    public int getBaseHp() {
        return baseHp;
    }

    @Override
    public String toString() {
        return "DotaHero{name='" + name + "', attr='" + primaryAttribute +
                "', baseHp=" + baseHp + ", maxHp=" + getMaxHp() + "}";
    }
}
