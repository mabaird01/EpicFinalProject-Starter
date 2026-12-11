public class Shark extends SeaCreature {
    public Shark(String name) { super(name, 12); }

    @Override
    public int getPreferredApproach() { return 1; }

    @Override
    public String interact() {
        return super.interact() + " It circles, agitated. Panic would be a mistake.";
    }
}
