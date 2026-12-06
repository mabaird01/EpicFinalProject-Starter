/**
 * A tech specialist that breaks into systems instead of fighting.
 * Hackers improve mission success odds by 10%.
 */
public class Hacker extends Character {

    private int systemsHacked;

    public Hacker(String name) {
        super(name, 7);
        this.systemsHacked = 0;
    }

    public int getSystemsHacked() {
        return systemsHacked;
    }

    /** Hacker-only ability: breaks into a system. */
    public void hackSystem() {
        systemsHacked++;
        System.out.println(getName() + " bypasses the firewall and hacks into the mainframe!");
        System.out.println("Systems hacked so far: " + systemsHacked + ".");
    }

    @Override
    public int getSuccessBonus() {
        return 10;
    }

    @Override
    public String getType() {
        return "Hacker";
    }

    @Override
    public void performAction() {
        hackSystem();
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Systems Hacked: " + systemsHacked;
    }
}