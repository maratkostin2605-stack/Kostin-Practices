package practice08;

public class AlchemistHero extends StrengthHero {
    private int greevilsGreedBonusGold;
    private boolean chemicalRageActive;

    public AlchemistHero(String name, int baseHp, int strength, int greevilsGreedBonusGold) {
        super(name, baseHp, strength);
        this.greevilsGreedBonusGold = Math.max(0, greevilsGreedBonusGold);
        this.chemicalRageActive = false;
    }

    public String chemicalRage() {
        chemicalRageActive = true;
        return getName() + " активує Chemical Rage! Регенерація та швидкість атаки значно зросли.";
    }

    @Override
    public int getMaxHp() {
        int rageBonusHp = chemicalRageActive ? 500 : 0;
        return super.getMaxHp() + rageBonusHp;
    }

    public int getGreevilsGreedBonusGold() {
        return greevilsGreedBonusGold;
    }

    public boolean isChemicalRageActive() {
        return chemicalRageActive;
    }

    @Override
    public String toString() {
        return "AlchemistHero{" + super.toString() +
                ", bonusGold=" + greevilsGreedBonusGold +
                ", rageActive=" + chemicalRageActive + "}";
    }
}
