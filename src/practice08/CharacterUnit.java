package practice08;

public class CharacterUnit {
    private String name;
    protected int hp;
    protected int maxHp;
    protected int armor;

    public CharacterUnit(String name, int maxHp, int armor) {
        this.name = name;
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
        this.armor = Math.max(0, armor);
    }

    public void takeDamage(int rawDamage) {
        if (rawDamage <= 0 || hp <= 0) {
            return;
        }
        int effectiveDamage = Math.max(1, rawDamage - armor);
        hp = Math.max(0, hp - effectiveDamage);
    }

    protected String buildHpBar() {
        int barLength = 10;
        int filled = (int) Math.round(((double) hp / maxHp) * barLength);
        filled = Math.max(0, Math.min(barLength, filled));
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            bar.append(i < filled ? "#" : "-");
        }
        bar.append("]");
        return bar.toString();
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public String toString() {
        return "CharacterUnit{name='" + name + "', HP " + buildHpBar() +
                " " + hp + "/" + maxHp + ", armor=" + armor + "}";
    }
}
