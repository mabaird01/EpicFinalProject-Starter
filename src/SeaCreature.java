/** Parent class for underwater creatures (a subclass of Creature). */
public class SeaCreature extends Creature {

    public SeaCreature(String name, int power) {
        super(name, power);
    }

    @Override
    public String interact() {
        return getName() + " drifts through the water toward you.";
    }
}
