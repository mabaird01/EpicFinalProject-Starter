/**
 * A front-line fighter that relies on strength and special attacks.
 */
public class Warrior extends Character {

    private int rage;

    public Warrior(String name) {
        super(name, 10);
        this.rage = 0;
    }

    public int getRage() {
        return rage;
    }

    /**
     * Warrior-only ability: a powerful strike that builds rage.
     */
    public void specialAttack() {
        rage += 5;
        System.out.println(getName() + " unleashes a mighty special attack for "
                + (getPower() * 2) + " damage!");
        System.out.println("Rage is now " + rage + ".");
    }

    @Override
    public String getType() {
        return "Warrior";
    }

    @Override
    public void performAction() {
        specialAttack();
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Rage: " + rage;
    }
}