package practice09;

public class ArcaneMage extends AbstractHeroUnit {
    private final int intellect;
    private final int spellPower;

    public ArcaneMage(String name, int hp, int intellect, int spellPower) {
        super(name, hp);
        this.intellect = Math.max(1, intellect);
        this.spellPower = Math.max(1, spellPower);
    }

    @Override
    public int getCombatPower() {
        return intellect * 4 + spellPower * 5 + hp / 10;
    }

    @Override
    public String getRole() {
        return "Mage";
    }

    public int getIntellect() {
        return intellect;
    }

    public int getSpellPower() {
        return spellPower;
    }
}
