package practice09;

public class HeroCharacter {
    private final String nickname;
    private int baseStrength;
    private WeaponItem equippedWeapon;

    public HeroCharacter(String nickname, int baseStrength) {
        this.nickname = (nickname == null || nickname.isBlank()) ? "Герой" : nickname;
        this.baseStrength = Math.max(1, baseStrength);
        this.equippedWeapon = null;
    }

    public void equip(WeaponItem newWeapon) {
        this.equippedWeapon = newWeapon;
    }

    public void unequip() {
        this.equippedWeapon = null;
    }

    public int attack() {
        int weaponBonus = (equippedWeapon != null) ? equippedWeapon.useWeapon() : 0;
        return baseStrength + weaponBonus;
    }

    public String getNickname() {
        return nickname;
    }

    public int getBaseStrength() {
        return baseStrength;
    }

    public WeaponItem getEquippedWeapon() {
        return equippedWeapon;
    }

    @Override
    public String toString() {
        return "HeroCharacter{nickname='" + nickname + "', strength=" + baseStrength +
                ", weapon=" + equippedWeapon + "}";
    }
}
