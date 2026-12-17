package practice09;

import java.util.Locale;

public abstract class AbstractHeroUnit {
    private final String name;
    protected int hp;

    public AbstractHeroUnit(String name, int hp) {
        this.name = (name == null || name.isBlank()) ? "Герой" : name.trim();
        this.hp = Math.max(1, hp);
    }

    public abstract int getCombatPower();

    public abstract String getRole();

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%s] %s (HP=%d, power=%d)",
                getRole(), name, hp, getCombatPower());
    }
}
