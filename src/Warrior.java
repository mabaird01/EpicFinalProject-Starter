/**
 * A front-line fighter that relies on strength and special attacks.
 * Warriors are tough: they take 25% less damage.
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

    /** Warrior-only ability: a powerful strike that builds rage. */
    public void specialAttack() {
        rage += 5;
        System.out.println(getName() + " unleashes a mighty special attack for "
                + (getPower() * 2) + " damage!");
        System.out.println("Rage is now " + rage + ".");
    }

    @Override
    public int takeDamage(int amount) {
        // Armor reduces incoming damage by 25% (rounded up)
        return super.takeDamage((int) Math.ceil(amount * 0.75));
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