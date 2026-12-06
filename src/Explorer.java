/**
 * A scout who searches unknown places for valuable discoveries.
 * Explorers improve mission success odds by 5%.
 */
public class Explorer extends Character {

    private static final String[] ARTIFACTS = {
        "Ancient Star Map", "Crystal Compass", "Alien Relic",
        "Lost Data Core", "Glowing Meteor Shard"
    };

    private int artifactsFound;

    public Explorer(String name) {
        super(name, 8);
        this.artifactsFound = 0;
    }

    public int getArtifactsFound() {
        return artifactsFound;
    }

    /** Explorer-only ability: searches for an artifact. */
    public void findArtifact() {
        String artifact = ARTIFACTS[artifactsFound % ARTIFACTS.length];
        artifactsFound++;
        System.out.println(getName() + " explores the unknown and discovers: " + artifact + "!");
        System.out.println("Artifacts found so far: " + artifactsFound + ".");
    }

    @Override
    public int getSuccessBonus() {
        return 5;
    }

    @Override
    public String getType() {
        return "Explorer";
    }

    @Override
    public void performAction() {
        findArtifact();
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Artifacts Found: " + artifactsFound;
    }
}