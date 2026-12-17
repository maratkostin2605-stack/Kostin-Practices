package practice10;

public abstract class AbstractMilitaryUnit {
    private final String unitName;
    protected int hp;

    public AbstractMilitaryUnit(String unitName, int hp) {
        this.unitName = (unitName == null || unitName.isBlank()) ? "Юніт" : unitName.trim();
        this.hp = Math.max(1, hp);
    }

    public abstract int getMoveSpeed();

    public String getUnitName() {
        return unitName;
    }

    public int getHp() {
        return hp;
    }
}
