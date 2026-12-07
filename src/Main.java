public class Main {
    public static void main(String[] args) {
        Character newton = new Newton();
        Character galileo = new Galileo();
        Character einstein = new Einstein();

        System.out.println("=== Starting stats ===");
        newton.displayStats();
        galileo.displayStats();
        einstein.displayStats();

        System.out.println("\n=== Newton: weapon level 10 ===");
        for (int i = 0; i < 9; i++) newton.getWeapon().levelUp();
        newton.displayStats();

        System.out.println("\n=== Newton: equip Gloves + Treads ===");
        Accessory gloves = new ZeroFrictionGloves();
        Accessory treads = new MercurysTreads();
        Accessory ring = new RadiumRing();
        newton.equipAccessory(gloves);
        newton.equipAccessory(treads);
        newton.displayStats();

        System.out.println("\n=== Edge cases ===");
        newton.equipAccessory(ring);
        newton.equipAccessory(null);
        newton.unequipAccessory(ring);

        System.out.println("\n=== Combat ===");
        galileo.attack(newton);
        einstein.attack(galileo);
        newton.attack(einstein);
        einstein.displayStats();

        System.out.println("\n=== Level up ===");
        einstein.levelUp();
        einstein.displayStats();
        newton.unequipAccessory(gloves);
        newton.displayStats();
    }
}
