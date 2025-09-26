package monsters;

/**
 * A horror character called Trashman:
 *  vulnerable to fire, sunlight, and electricity.
 */
public class Trashman extends HorrorCharacter {

    /**
     * Creates a new Trashman with a special string name,
     * default health of 75, and the regular trashman vulnerabilities.
     * @param name the trashman's name.
     */
    public Trashman(String name) {
        super(name, 75, new Vulnerability[]{
                Vulnerability.FIRE,
                Vulnerability.SUNLIGHT,
                Vulnerability.ELECTRICITY
        });
    }

    /**
     * Implements an attack for trashman:
     * launches trash everywhere, eats it too.
     */
    @Override
    public void attack() {
        System.out.println(getName() + " throws trash all over the place, then starts eating garbage! Victim is utterly repulsed... and covered in trash.");
    }

    /**
     * Implements a way for Trashman to flee:
     * takes refuge in a dumpster.
     */
    @Override
    public void flee() {
        System.out.println(getName() + " sluggishly shuffles off into a nearby dumpster.");
    }

}
