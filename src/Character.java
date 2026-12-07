public interface Character {
    String getName();
    String getRole();
    int getBaseHP();
    int getCalculatedHP();
    int getMaxHP();
    int getBaseMana();
    int getCalculatedMana();
    int getMaxMana(); //เพิ่ม
    int getBaseAgility();
    int getCalculatedAgility();
    int getLevel();
    void levelUp();

    Weapon getWeapon(); //เพิ่ม
    int getAttackDamage(); //เพิ่ม
    int getAttackManaCost(); //เพิ่ม

    void attack(Character target);
    void takeDamage(int damage);
    void equipAccessory(Accessory item);
    void unequipAccessory(Accessory item);
    boolean isAlive();

    void displayStats(); //เพิ่ม
}
