package practice08;

public class ShieldedPaladin extends CharacterUnit {
    private int shieldPoints;

    public ShieldedPaladin(String name, int maxHp, int armor, int shieldPoints) {
        super(name, maxHp, armor);
        this.shieldPoints = Math.max(0, shieldPoints);
    }

    @Override
    public void takeDamage(int rawDamage) {
        if (rawDamage <= 0) {
            return;
        }
        if (shieldPoints > 0) {
            if (rawDamage <= shieldPoints) {
                shieldPoints -= rawDamage;
                return;
            } else {
                int remainingDamage = rawDamage - shieldPoints;
                shieldPoints = 0;
                super.takeDamage(remainingDamage);
                return;
            }
        }
        super.takeDamage(rawDamage);
    }

    public int getShieldPoints() {
        return shieldPoints;
    }

    @Override
    public String toString() {
        String shieldStatus = shieldPoints > 0 ? ("Щит: " + shieldPoints) : "Щит пробито";
        return "ShieldedPaladin{name='" + getName() + "', HP " + buildHpBar() +
                " " + getHp() + "/" + getMaxHp() + ", armor=" + getArmor() + ", " + shieldStatus + "}";
    }
}
