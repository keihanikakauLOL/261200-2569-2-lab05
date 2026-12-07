public abstract class BaseWeapon implements Weapon {
    public static final int MAX_LEVEL = 99;
    public static final double GROWTH_DAMAGE_MULTIPLIER = 0.25;
    public static final double GROWTH_MANA_COST_MULTIPLIER = 0.05;
    public static final double GROWTH_WEIGHT_MULTIPLIER = 0.02;

    private final String name;
    private final int baseDamage;
    private final int baseManaCost;
    private final int baseWeight;
    private int level = 1;

    protected BaseWeapon(String name, int baseDamage, int baseManaCost, int baseWeight) {
        this.name = name;
        this.baseDamage = baseDamage;
        this.baseManaCost = baseManaCost;
        this.baseWeight = baseWeight;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void levelUp() {
        if (level >= MAX_LEVEL) {
            System.out.println(name + " is already at max level (" + MAX_LEVEL + ").");
            return;
        }
        level++;
    }

    @Override
    public int getBaseDamage() {
        return baseDamage;
    }

    @Override
    public int getCalculatedDamage() {
        // คูณตัวคูณจาก Accessory ไปคูณใน BaseCharacter เอา เพราะคนใส่ accessory คือ Character ไม่ใช่ Weapon
        return (int) Math.round(baseDamage * (1 + GROWTH_DAMAGE_MULTIPLIER * (level - 1)));
    }

    @Override
    public int getBaseManaCost() {
        return baseManaCost;
    }

    @Override
    public int getCalculatedManaCost() {
        // คูณตัวคูณจาก Accessory ไปคูณใน BaseCharacter เอา เพราะคนใส่ accessory คือ Character ไม่ใช่ Weapon
        return (int) Math.round(baseManaCost * (1 + GROWTH_MANA_COST_MULTIPLIER * (level - 1)));
    }

    @Override
    public int getBaseWeight() {
        return baseWeight;
    }

    @Override
    public int getCalculatedWeight() {
        // คูณตัวคูณจาก Accessory ไปคูณใน BaseCharacter เอา เพราะคนใส่ accessory คือ Character ไม่ใช่ Weapon
        return (int) Math.round(baseWeight * (0.1 + GROWTH_WEIGHT_MULTIPLIER * level));
    }
}
