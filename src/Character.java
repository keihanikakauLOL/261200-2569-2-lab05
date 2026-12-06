public interface Character {
    String getName();
    String getRole();
    int getBaseHP();
    int getCalculatedHP();
    int getBaseMana();
    int getCalculatedMana();
    int getBaseAgility();
    int getCalculatedAgility();
    int getLevel();
    void levelUp();
    void attack(Character target);
    void takeDamage(int damage);
    void equipAccessory(Accessory item);
    void unequipAccessory(Accessory item);
    boolean isAlive();
}
