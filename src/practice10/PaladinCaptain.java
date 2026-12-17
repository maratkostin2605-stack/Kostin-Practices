package practice10;

public class PaladinCaptain extends AbstractMilitaryUnit implements RangedAttacker, FieldHealer {
    private final int range;
    private final int shotDamage;
    private final int healAmount;

    public PaladinCaptain(String unitName, int hp, int range, int shotDamage, int healAmount) {
        super(unitName, hp);
        this.range = Math.max(1, range);
        this.shotDamage = Math.max(1, shotDamage);
        this.healAmount = Math.max(1, healAmount);
    }

    @Override
    public int getMoveSpeed() {
        return 6;
    }

    @Override
    public int getAttackRange() {
        return range;
    }

    @Override
    public int fireShot() {
        return shotDamage;
    }

    @Override
    public int healAlly() {
        return healAmount;
    }
}
