import java.util.ArrayList;

public abstract class BaseCharacter implements Character {
    public static final int MAX_LEVEL = 99;
    public static final int MAX_ACCESSORIES = 2;
    public static final int MIN_AGILITY = 10;
    public static final double GROWTH_LEVEL_MULTIPLIER = 0.03;

    private final String name;
    private final String role;
    private final int baseHP;
    private final int baseMana;
    private final int baseAgility;
    private final Weapon weapon;
    private final ArrayList<Accessory> accessories = new ArrayList<>();

    private int level = 1;
    private int hp;
    private int mana;

    protected BaseCharacter(String name, String role, int baseHP, int baseMana, int baseAgility, Weapon weapon) {
        this.name = name;
        this.role = role;
        this.baseHP = baseHP;
        this.baseMana = baseMana;
        this.baseAgility = baseAgility;
        this.weapon = weapon;
        this.hp = baseHP;
        this.mana = baseMana;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public int getBaseHP() {
        return baseHP;
    }

    @Override
    public int getCalculatedHP() {
        return hp;
    }

    @Override
    public int getBaseMana() {
        return baseMana;
    }

    @Override
    public int getCalculatedMana() {
        return mana;
    }

    @Override
    public int getMaxMana() {
        int max = (int) Math.round(baseMana * levelMultiplier());
        for (Accessory a : accessories) max += a.getMaxCharacterManaBonus();
        return max;
    }

    @Override
    public int getBaseAgility() {
        return baseAgility;
    }

    private double levelMultiplier() {
        return 1 + GROWTH_LEVEL_MULTIPLIER * (level - 1);
    }

    @Override
    public int getMaxHP() {
        return (int) Math.round(baseHP * levelMultiplier());
    }

    @Override
    public int getCalculatedAgility() {
        double agility = baseAgility * levelMultiplier();
        double weightMultiplier = 1.0;
        for (Accessory a : accessories) {
            agility += a.getAgilityBonus();
            weightMultiplier *= a.getWeaponWeightBonus();
        }
        agility -= weapon.getCalculatedWeight() * weightMultiplier;
        return (int) Math.max(MIN_AGILITY, Math.round(agility));
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void levelUp() {
        if (!isAlive()) {
            System.out.println(name + " is defeated and cannot level up.");
            return;
        }
        if (level >= MAX_LEVEL) {
            System.out.println(name + " is already at max level (" + MAX_LEVEL + ").");
            return;
        }
        level++;
        hp = getMaxHP();
        mana = getMaxMana();
    }

    @Override
    public int getAttackDamage() {
        double multiplier = 1.0;
        for (Accessory a : accessories) multiplier *= a.getDamageBonus();
        return (int) Math.round(weapon.getCalculatedDamage() * multiplier);
    }

    @Override
    public int getAttackManaCost() {
        double multiplier = 1.0;
        for (Accessory a : accessories) multiplier *= a.getWeaponManaCostBonus();
        return (int) Math.round(weapon.getCalculatedManaCost() * multiplier);
    }

    @Override
    public void attack(Character target) {
        if (target == null) {
            System.out.println(name + " has no target.");
            return;
        }
        if (!isAlive()) {
            System.out.println(name + " is already dead.");
            return;
        }

        int cost = getAttackManaCost();

        if (mana < cost) {
            System.out.println(name + " does not have enough mana (" + mana + "/" + cost + ").");
            return;
        }
        mana -= cost;
        int damage = getAttackDamage();
        System.out.println(name + " attacks " + target.getName() + " with " + weapon.getName()
                + " for " + damage + " damage (-" + cost + " mana).");
        target.takeDamage(damage);
    }

    @Override
    public void takeDamage(int damage) {
        if (damage < 0) {
            System.out.println("Damage cannot be negative.");
            return;
        }
        hp = Math.max(0, hp - damage);
    }

    @Override
    public void equipAccessory(Accessory item) {
        if (item == null) {
            System.out.println("Cannot equip: item is null.");
            return;
        }
        if (accessories.size() >= MAX_ACCESSORIES) {
            System.out.println(name + " cannot equip " + item.getName() + ": slots are full.");
            return;
        }
        if (accessories.contains(item)) {
            System.out.println(name + " is already wearing " + item.getName() + ".");
            return;
        }
        accessories.add(item);
        mana = Math.min(mana + item.getMaxCharacterManaBonus(), getMaxMana());
    }

    @Override
    public void unequipAccessory(Accessory item) {
        if (item == null || !accessories.contains(item)) {
            System.out.println(name + " is not wearing that item.");
            return;
        }
        accessories.remove(item);
        mana = Math.min(mana, getMaxMana());
    }

    @Override
    public void displayStats() {
        System.out.println("========== " + name + " ==========");
        System.out.println("Role     : " + role + "   Level: " + level + "/" + MAX_LEVEL);
        System.out.println("Status   : " + (isAlive() ? "Alive" : "Defeated"));
        System.out.println("HP       : " + hp + " / " + getMaxHP());
        System.out.println("Mana     : " + mana + " / " + getMaxMana());
        System.out.println("Agility  : " + getCalculatedAgility());
        System.out.println("Weapon   : " + weapon.getName());
        System.out.println("  Damage    : " + getAttackDamage());
        System.out.println("  Mana cost : " + getAttackManaCost());

        System.out.print("Accessories (" + accessories.size() + "/" + MAX_ACCESSORIES + "): ");
        if (accessories.isEmpty()) {
            System.out.println("none");
        } else {
            System.out.println();
            for (Accessory a : accessories) {
                System.out.println("  - " + a.getName());
            }
        }
        System.out.println("==============================");
    }
}
