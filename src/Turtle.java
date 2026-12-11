public class Turtle extends SeaCreature {
    public Turtle(String name) { super(name, 5); }

    @Override
    public int getPreferredApproach() { return 2; }

    @Override
    public String interact() {
        return super.interact() + " It blocks the cave entrance and only respects those who stand firm.";
    }
}
