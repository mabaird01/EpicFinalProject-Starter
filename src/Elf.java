public class Elf extends Creature {
    public Elf(String name) { super(name, 6); }

    @Override
    public int getPreferredApproach() { return 3; }

    @Override
    public String interact() {
        return super.interact() + " Her camp lies in ruins and she looks like she could use a helping hand.";
    }
}
