package monsters;

/**
 * A werewolf horror character:
 * vulnerable to silver.
 */
public class Werewolf extends HorrorCharacter implements Transformable {

    /**
     * Creates a new Zombie with a special string name,
     * default health of 100, and the regular werewolf vulnerabilities.
     * @param name the werewolf's name.
     */
    public Werewolf(String name) {
        super(name, 100, new Vulnerability[]{
                Vulnerability.SILVER
        });
    }

    /**
     * Implements an attack for werewolf:
     * slashes victim's face with claws.
     */
    @Override
    public void attack() {
        System.out.println(getName() + " viciously unleashes a flurry of claw slashes to the victim's face!");
    }

    /**
     * Implements a way for Werewolf to flee:
     * takes refuge in the forest.
     */
    @Override
    public void flee() {
        System.out.println(getName() + " sprints away on all fours into the forest.");
    }

    /**
     * Implements a way for Werewolf to transform:
     * they turn from human form to wolf.
     */
    @Override
    public void transform(){
        System.out.println(getName() + " transforms from unremarkable human into a beastly wolf beneath the full moon!");
    }

}
