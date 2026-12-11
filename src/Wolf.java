public class Wolf extends Creature {
    public Wolf(String name) { super(name, 8); }

    @Override
    public int getPreferredApproach() { return 2; }

    @Override
    public String interact() {
        return super.interact() + " It growls, testing whether you are strong enough to stand your ground.";
    }
}
