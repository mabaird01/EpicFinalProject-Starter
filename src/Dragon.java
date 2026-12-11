public class Dragon extends Creature {
    public Dragon(String name) { super(name, 14); }

    @Override
    public int getPreferredApproach() { return 1; }

    @Override
    public String interact() {
        return super.interact() + " Smoke curls from its nostrils, but it seems to enjoy a calm voice and a good riddle.";
    }
}
