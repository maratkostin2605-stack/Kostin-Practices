package practice08;

public class EnchantedSword extends Weapon {
    private String element;
    private int magicPower;
    private int enchantmentLevel;

    public EnchantedSword(String title, int baseDamage, String element, int magicPower, int enchantmentLevel) {
        super(title, baseDamage);
        this.element = element;
        this.magicPower = Math.max(0, magicPower);
        this.enchantmentLevel = Math.max(0, enchantmentLevel);
    }

    @Override
    public int calculateDamage() {
        return super.calculateDamage() + magicPower * enchantmentLevel;
    }

    public int getMagicBonusDamage() {
        return magicPower * enchantmentLevel;
    }

    public String getElement() {
        return element;
    }

    public int getMagicPower() {
        return magicPower;
    }

    public int getEnchantmentLevel() {
        return enchantmentLevel;
    }

    @Override
    public String toString() {
        return "EnchantedSword{title='" + getTitle() +
                "', physicalDamage=" + getBaseDamage() +
                ", element='" + element + "'" +
                ", magicPower=" + magicPower +
                ", level=" + enchantmentLevel +
                ", magicBonus=" + getMagicBonusDamage() +
                ", totalDamage=" + calculateDamage() + "}";
    }
}
