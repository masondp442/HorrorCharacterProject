package monsters;

/**
 * An abstract base class for all horror characters
 * that stores shared attributes for name, health, and vulnerabilities.
 */
public abstract class HorrorCharacter {
    private String name;
    private int health;
    private Vulnerability[] vulnerabilities;

    /**
     * Constructs a new horror character.
     * @param name gives the character's name.
     * @param health shows character's starting health points.
     * @param vulnerabilities lists character's weaknesses.
     */
    protected HorrorCharacter(String name, int health, Vulnerability[] vulnerabilities) {
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities;
    }

    /**
     * Method allowing the character to perform an attack
     * in a unique way to each subclass.
     */
    public abstract void attack();

    /**
     * Method allowing the character to flee
     * in a unique way to each subclass.
     */
    public abstract void flee();

    /**
     * Get the character's name.
     * @return the character's name.
     */
    public String getName()  {
        return name;
    }

    /**
     * Get the character's health.
     * @return the character's health.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Get the character's vulnerabilities.
     * @return the character's vulnerabilities.
     */
    public Vulnerability[] getVulnerabilities() {
        return vulnerabilities;
    }

}

