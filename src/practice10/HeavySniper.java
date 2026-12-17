package practice10;

public class HeavySniper extends AbstractMilitaryUnit implements RangedAttacker {
    private final int range;
    private final int shotDamage;

    public HeavySniper(String unitName, int hp, int range, int shotDamage) {
        super(unitName, hp);
        this.range = Math.max(1, range);
        this.shotDamage = Math.max(1, shotDamage);
    }

    @Override
    public int getMoveSpeed() {
        return 4;
    }

    @Override
    public int getAttackRange() {
        return range;
    }

    @Override
    public int fireShot() {
        return shotDamage;
    }
}
