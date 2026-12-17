package practice09;

public class TankWarrior extends AbstractHeroUnit {
    private final int armor;

    public TankWarrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = Math.max(0, armor);
    }

    @Override
    public int getCombatPower() {
        return hp / 4 + armor * 6;
    }

    @Override
    public String getRole() {
        return "Tank";
    }

    public int getArmor() {
        return armor;
    }
}
