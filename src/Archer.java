/** A ranged specialist with perfect aim. */
public class Archer extends Character {

    public Archer(String name) {
        super(name, 10);
    }

    @Override
    public String getRole() { return "Archer"; }

    @Override
    public String performAction() {
        return getName() + " draws the bowstring and fires a flawless shot!";
    }
}
