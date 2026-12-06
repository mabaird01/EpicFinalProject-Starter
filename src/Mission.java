/**
 * Represents a mission or quest in the game.
 *
 * Week 4: missions now have a difficulty and rewards, and track how many
 * times they have been completed.
 */
public class Mission {

    private String title;
    private String description;
    private int difficulty;     // 1 (easy) to 3 (hard)
    private int xpReward;
    private int creditReward;
    private boolean completed;
    private int timesCompleted;

    public Mission(String title) {
        this(title, "No description.", 1, 25, 20);
    }

    public Mission(String title, String description, int difficulty,
                   int xpReward, int creditReward) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.xpReward = xpReward;
        this.creditReward = creditReward;
        this.completed = false;
        this.timesCompleted = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getXpReward() {
        return xpReward;
    }

    public int getCreditReward() {
        return creditReward;
    }

    public boolean isCompleted() {
        return completed;
    }

    public int getTimesCompleted() {
        return timesCompleted;
    }

    /** Marks the mission as completed and counts the success. */
    public void completeMission() {
        completed = true;
        timesCompleted++;
    }

    public String getSummary() {
        return title + " | Difficulty: " + difficulty
                + " | Reward: " + xpReward + " XP, " + creditReward + " credits"
                + " | " + (completed ? "Completed x" + timesCompleted : "Not completed");
    }
}