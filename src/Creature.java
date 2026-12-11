/**
 * Parent class for creatures met in the adventures.
 * Approaches: 1 = Speak calmly, 2 = Show strength, 3 = Offer help.
 */
public class Creature {

    private String name;
    private int power;

    public Creature(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() { return name; }

    /** Also used as the damage dealt when the player picks the wrong approach. */
    public int getPower() { return power; }

    /** The approach this creature responds to. Overridden by subclasses. */
    public int getPreferredApproach() {
        return 1;
    }

    /** Describes the creature's behavior. Subclasses add a hint. */
    public String interact() {
        return name + " watches you carefully.";
    }
}
