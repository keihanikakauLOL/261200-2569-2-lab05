public interface Weapon {
    String getName();
    int getLevel();
    void levelUp();
    int getBaseDamage();
    int getCalculatedDamage();
    int getBaseManaCost();
    int getCalculatedManaCost();
    int getBaseWeight();
    int getCalculatedWeight();
}