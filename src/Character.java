/**
 * Parent class for all companions the player can recruit.
 * Subclasses (Warrior, Wizard, Archer) override getRole() and performAction().
 */
public class Character {

    private String name;
    private int power;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() { return name; }
    public int getPower() { return power; }
    public void setName(String name) { this.name = name; }
    public void setPower(int power) { this.power = power; }

    /** The role used to match companions to obstacles. Overridden by subclasses. */
    public String getRole() {
        return "Adventurer";
    }

    /** Polymorphic action. Each subclass provides its own behavior. */
    public String performAction() {
        return name + " takes a brave step forward.";
    }

    public String getSummary() {
        return "[" + getRole() + "] " + name + " | Power: " + power;
    }
}
