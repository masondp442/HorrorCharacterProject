package monsters;
/**
 * An application for creating different monsters
 * and demonstrating their attack, flee, and transform methods.
 */
public class HorrorCharacterApp {
    /**
     * Program entry point.
     * Creates instances of the horror characters
     * and calls their actions.
     * @param args unused argument
     */
    public static void main(String[] args) {
        Vampire vamp = new Vampire("Vlad");
        Zombie zomb = new Zombie("Cranberry");
        Werewolf wolf = new Werewolf("Harry");
        Trashman trash = new Trashman("Frank");

        System.out.println(" **** V A M P I R E **** ");
        vamp.attack();
        vamp.flee();
        vamp.transform();

        System.out.println("\n **** Z O M B I E ****");
        zomb.attack();
        zomb.flee();

        System.out.println("\n **** W E R E W O L F ****");
        wolf.attack();
        wolf.flee();
        wolf.transform();

        System.out.println("\n **** T R A S H M A N ****");
        trash.attack();
        trash.flee();
    }
}
