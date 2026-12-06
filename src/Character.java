/**
 * Parent class for every character in the game.
 *
 * Week 3: This class is now the base of an inheritance hierarchy.
 * Subclasses (Warrior, Hacker, Explorer) override performAction() and
 * getSummary() so each character type behaves differently.
 *
 * Note: this class shares its name with java.lang.Character. Inside this
 * project, "Character" always refers to this class.
 */
public class Character {

    private String name;
    private int power;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    /**
     * The character's role, shown in summaries. Subclasses override this.
     */
    public String getType() {
        return "Character";
    }

    /**
     * Performs the character's action. Subclasses override this with
     * their own behavior (polymorphism).
     */
    public void performAction() {
        System.out.println(name + " stands ready, waiting for orders.");
    }

    public String getSummary() {
        return getType() + ": " + name + " | Power: " + power;
    }
}