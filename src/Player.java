/**
 * Represents the player in the game.
 *
 * Week 4: the player now tracks score, credits, and missions completed.
 */
public class Player {

    private String name;
    private int level;
    private GameMode gameMode;
    private int score;
    private int credits;
    private int missionsCompleted;

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.gameMode = null;
        this.score = 0;
        this.credits = 50;
        this.missionsCompleted = 0;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public int getScore() {
        return score;
    }

    public int getCredits() {
        return credits;
    }

    public int getMissionsCompleted() {
        return missionsCompleted;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }

    public void addScore(int points) {
        score += points;
    }

    public void addCredits(int amount) {
        credits += amount;
    }

    /**
     * Spends credits if the player can afford it.
     *
     * @return true if the purchase succeeded
     */
    public boolean spendCredits(int amount) {
        if (amount > credits) {
            return false;
        }
        credits -= amount;
        return true;
    }

    public void recordMissionSuccess() {
        missionsCompleted++;
    }
}