public abstract class BaseAccessory implements Accessory {
    private final String name;
    private final double damageBonus;
    private final double weaponManaCostBonus;
    private final int maxCharacterManaBonus;
    private final int agilityBonus;
    private final double weaponWeightBonus;

    protected BaseAccessory (String name, double damageBonus, double weaponManaCostBonus, int maxCharacterManaBonus, int agilityBonus, double weaponWeightBonus) {
        this.name = name;
        this.damageBonus = damageBonus;
        this.weaponManaCostBonus = weaponManaCostBonus;
        this.maxCharacterManaBonus = maxCharacterManaBonus;
        this.agilityBonus = agilityBonus;
        this.weaponWeightBonus = weaponWeightBonus;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getDamageBonus() {
        return damageBonus;
    }

    @Override
    public double getWeaponManaCostBonus() {
        return weaponManaCostBonus;
    }

    @Override
    public int getMaxCharacterManaBonus() {
        return maxCharacterManaBonus;
    }
    @Override
    public int getAgilityBonus() {
        return agilityBonus;
    }

    @Override
    public double getWeaponWeightBonus() {
        return weaponWeightBonus;
    }
}
