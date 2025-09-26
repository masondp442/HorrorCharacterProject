package monsters;

/**
 * A vampire horror character:
 * vulnerable to garlic, holy water, and sunlight,
 * with the ability to transform into a bat.
 */
public class Vampire extends HorrorCharacter implements Transformable {

    /**
     * Creates a new Vampire with a special string name,
     * default health of 85, and the regular vampire vulnerabilities.
     * @param name the vampire's name.
     */
    public Vampire(String name) {
        super(name, 85, new Vulnerability[]{
                Vulnerability.GARLIC,
                Vulnerability.HOLY_WATER,
                Vulnerability.SUNLIGHT
        });
    }

    /**
     * Implements an attack for Vampire:
     * bites the victim with sharp fangs.
     */
    @Override
    public void attack() {
        System.out.println(getName() + " painfully penetrates the victim's flesh with their sharp fangs!");
    }

    /**
     * Implements a way for Vampire to flee:
     * flies away using a cape.
     */
    @Override
    public void flee() {
        System.out.println(getName() + " uses their cape to fly up into the sky.");
    }

    /**
     * Implements a way for Vampire to transform:
     * into a bat.
     */
    @Override
    public void transform(){
        System.out.println(getName() + " transforms into a spooky bat!");
    }
}


