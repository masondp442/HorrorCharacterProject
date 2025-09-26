package monsters;

/**
 * A zombie horror character:
 * vulnerable to fire and holy water.
 */
public class Zombie extends HorrorCharacter {

    /**
     * Creates a new Zombie with a special string name,
     * default health of 60, and the regular zombie vulnerabilities.
     * @param name the zombie's name.
     */
    public Zombie(String name) {
        super(name, 60, new Vulnerability[]{
                Vulnerability.FIRE,
                Vulnerability.HOLY_WATER
        });
    }

    /**
     * Implements an attack for Zombie:
     * chomp on the victim's flesh.
     */
    @Override
    public void attack() {
        System.out.println(getName() + " mindlessly lurches toward the victim to chomp on their flesh!");
    }

    /**
     * Implements a way for Zombie to flee:
     * stumble away.
     */
    @Override
    public void flee() {
        System.out.println(getName() + " stumbles off, making unnecessarily loud groaning noises.");
    }
}
