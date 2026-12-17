package practice10;

public class CombatMedic extends AbstractMilitaryUnit implements FieldHealer {
    private final int healAmount;

    public CombatMedic(String unitName, int hp, int healAmount) {
        super(unitName, hp);
        this.healAmount = Math.max(1, healAmount);
    }

    @Override
    public int getMoveSpeed() {
        return 7;
    }

    @Override
    public int healAlly() {
        return healAmount;
    }
}
