import java.util.ArrayList;
import java.util.Scanner;

/**
 * Parent class for the three adventures (books) in the library.
 * Subclasses override startAdventure() to provide their own story.
 */
public class Adventure {

    private String title;
    private Mission mission;

    public Adventure(String title) {
        this.title = title;
        this.mission = new Mission(title);
    }

    public String getTitle() { return title; }
    public Mission getMission() { return mission; }
    public boolean isCompleted() { return mission.isCompleted(); }

    /** Default behavior: print the header. Subclasses call super first. */
    public void startAdventure(Player player, Scanner input) {
        Utils.printHeader(title);
        System.out.println("Your adventure begins!");
    }

    /** Gives XP and score and displays the result. */
    protected void reward(Player player, int xp, int score) {
        player.addXp(xp);
        player.addScore(score);
        System.out.println("+" + xp + " XP | +" + score + " Score | Health: " + player.getHealth());
    }

    /** Marks the mission complete and gives the final reward. */
    protected void completeAdventure(Player player, int xp, int score, String message) {
        System.out.println();
        System.out.println(message);
        mission.completeMission();
        reward(player, xp, score);
        System.out.println("Mission complete: " + title);
    }

    /** Called when the player's health reaches 0. */
    protected void handleDefeat(Player player) {
        System.out.println();
        System.out.println("You collapse... the old librarian carries you safely back to the library.");
        player.restoreAfterDefeat();
        System.out.println("Health restored to " + player.getHealth() + ". Try again when you are ready.");
    }

    /** Lets the player pick a companion from their party. */
    protected Character chooseCompanion(Player player, Scanner input) {
        ArrayList<Character> party = player.getParty();
        System.out.println("Choose a companion:");
        for (int i = 0; i < party.size(); i++) {
            System.out.println((i + 1) + ". " + party.get(i).getSummary());
        }
        int choice = Utils.readIntInRange(input, "Companion number: ", 1, party.size());
        return party.get(choice - 1);
    }

    /**
     * Runs a series of creature encounters (used by the Forest and Sea adventures).
     * Polymorphism: each creature supplies its own preferred approach and description.
     *
     * @return true if every encounter was resolved, false if the player was defeated
     */
    protected boolean runCreatureEncounters(Player player, Scanner input, ArrayList<Creature> creatures) {
        for (Creature creature : creatures) {
            System.out.println();
            System.out.println(creature.interact());
            boolean resolved = false;

            while (!resolved) {
                System.out.println("1. Speak calmly");
                System.out.println("2. Show strength");
                System.out.println("3. Offer help");
                int max = 3;
                if (!player.getParty().isEmpty()) {
                    System.out.println("4. Ask a companion for help");
                    max = 4;
                }
                int choice = Utils.readIntInRange(input, "Your choice: ", 1, max);

                if (choice == 4) {
                    Character helper = chooseCompanion(player, input);
                    System.out.println(helper.performAction());
                    System.out.println(creature.getName() + " is impressed and lets you pass.");
                    reward(player, 10, 10);
                    resolved = true;
                } else if (choice == creature.getPreferredApproach()) {
                    System.out.println(creature.getName() + " responds well to your approach!");
                    reward(player, 20, 25);
                    resolved = true;
                } else {
                    System.out.println(creature.getName() + " reacts badly! You lose "
                            + creature.getPower() + " health.");
                    player.takeDamage(creature.getPower());
                    System.out.println("Health: " + player.getHealth());
                    if (!player.isAlive()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
