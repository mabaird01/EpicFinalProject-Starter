/** A spellcaster who handles magical obstacles. */
public class Wizard extends Character {

    public Wizard(String name) {
        super(name, 12);
    }

    @Override
    public String getRole() { return "Wizard"; }

    @Override
    public String performAction() {
        return getName() + " raises a staff and casts a shimmering spell!";
    }
}
