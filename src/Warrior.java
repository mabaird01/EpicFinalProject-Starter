/** A strong melee fighter. */
public class Warrior extends Character {

    public Warrior(String name) {
        super(name, 15);
    }

    @Override
    public String getRole() { return "Warrior"; }

    @Override
    public String performAction() {
        return getName() + " roars and unleashes a mighty special attack!";
    }
}
