package practice08;

public class Weapon {
    private String title;
    private int baseDamage;

    public Weapon(String title, int baseDamage) {
        this.title = title;
        this.baseDamage = Math.max(0, baseDamage);
    }

    public int calculateDamage() {
        return baseDamage;
    }

    public String getTitle() {
        return title;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    @Override
    public String toString() {
        return "Weapon{title='" + title + "', baseDamage=" + baseDamage + ", totalDamage=" + calculateDamage() + "}";
    }
}
