public class Mermaid extends SeaCreature {
    public Mermaid(String name) { super(name, 7); }

    @Override
    public int getPreferredApproach() { return 3; }

    @Override
    public String interact() {
        return super.interact() + " She is tangled in a fishing net and cannot free herself.";
    }
}
