import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Controls the main game flow and menu system.
 *
 * Week 4: Added a mission system. Characters are sent on missions with
 * random outcomes that change health, XP, level, score, and credits.
 */
public class Game {

    private static final int REST_COST = 20;

    private Scanner input;
    private Player player;
    private boolean running;
    private Random random;

    // Polymorphism: one list holds every kind of Character subclass.
    private ArrayList<Character> party;
    private ArrayList<Mission> missions;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
        random = new Random();
        party = new ArrayList<>();
        missions = new ArrayList<>();
        setupMissions();
    }

    /**
     * Creates the missions available in the game.
     */
    private void setupMissions() {
        missions.add(new Mission("Scout the Outskirts",
                "Look for threats near the base.", 1, 40, 30));
        missions.add(new Mission("Retrieve the Lost Cache",
                "Recover supplies from dangerous territory.", 2, 70, 60));
        missions.add(new Mission("Assault the Stronghold",
                "Strike the enemy's main base.", 3, 120, 100));
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    chooseGameMode();
                    break;
                case 3:
                    viewPlayer();
                    break;
                case 4:
                    addCharacter();
                    break;
                case 5:
                    viewCharacters();
                    break;
                case 6:
                    performCharacterAction();
                    break;
                case 7:
                    startMission();
                    break;
                case 8:
                    restCharacter();
                    break;
                case 9:
                    viewProgress();
                    break;
                case 10:
                    exitGame();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }

        input.close();
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1.  Create Player");
        System.out.println("2.  Choose Game Theme");
        System.out.println("3.  View Player");
        System.out.println("4.  Add Character");
        System.out.println("5.  View Characters");
        System.out.println("6.  Perform Character Action");
        System.out.println("7.  Start Mission");
        System.out.println("8.  Rest Character (" + REST_COST + " credits)");
        System.out.println("9.  View Progress");
        System.out.println("10. Exit");
        System.out.println("================================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
        System.out.println("You start with " + player.getCredits() + " credits.");
    }

    /**
     * Allows the user to choose a theme for the project.
     */
    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: " + player.getGameMode().getDisplayName());
    }

    /**
     * Displays current player information.
     */
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
        System.out.println("Score: " + player.getScore());
        System.out.println("Credits: " + player.getCredits());
    }

    /**
     * Creates a Warrior, Hacker, or Explorer and adds it to the party.
     * The new object is stored using a parent (Character) reference.
     */
    private void addCharacter() {
        System.out.println();
        System.out.println("Choose a character type:");
        System.out.println("1. Warrior");
        System.out.println("2. Hacker");
        System.out.println("3. Explorer");

        int type = Utils.readInt(input, "Enter character type: ");

        if (type < 1 || type > 3) {
            System.out.println("Invalid character type.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter character name: ");

        // Prevent two characters with the same name (makes selection clearer)
        for (Character existing : party) {
            if (existing.getName().equalsIgnoreCase(name)) {
                System.out.println("A character named " + name + " already exists.");
                return;
            }
        }

        Character character;
        switch (type) {
            case 1:
                character = new Warrior(name);
                break;
            case 2:
                character = new Hacker(name);
                break;
            default:
                character = new Explorer(name);
                break;
        }

        party.add(character);
        System.out.println(character.getType() + " " + character.getName()
                + " joined the party!");
    }

    /**
     * Displays every character in the party.
     * getSummary() runs the correct subclass version (polymorphism).
     */
    private void viewCharacters() {
        if (party.isEmpty()) {
            System.out.println("Your party is empty. Add a character first.");
            return;
        }

        Utils.printHeader("PARTY MEMBERS");
        for (int i = 0; i < party.size(); i++) {
            System.out.println((i + 1) + ". " + party.get(i).getSummary());
        }
    }

    /**
     * Lets the user pick one character (or the whole party) to act.
     * performAction() runs each subclass's own behavior (polymorphism).
     */
    private void performCharacterAction() {
        if (party.isEmpty()) {
            System.out.println("Your party is empty. Add a character first.");
            return;
        }

        viewCharacters();
        System.out.println("0. Entire party");

        int choice = Utils.readInt(input, "Choose a character number: ");

        if (choice == 0) {
            Utils.printHeader("PARTY ACTION");
            for (Character c : party) {
                c.performAction();
                System.out.println();
            }
        } else if (choice >= 1 && choice <= party.size()) {
            party.get(choice - 1).performAction();
        } else {
            System.out.println("Invalid character number.");
        }
    }

    /**
     * Shows the party and asks the user to pick one character.
     *
     * @return the chosen character, or null if the choice was invalid
     */
    private Character selectCharacter() {
        viewCharacters();
        int choice = Utils.readInt(input, "Choose a character number: ");

        if (choice < 1 || choice > party.size()) {
            System.out.println("Invalid character number.");
            return null;
        }
        return party.get(choice - 1);
    }

    /**
     * Shows the mission list and asks the user to pick one mission.
     *
     * @return the chosen mission, or null if the choice was invalid
     */
    private Mission selectMission() {
        Utils.printHeader("AVAILABLE MISSIONS");
        for (int i = 0; i < missions.size(); i++) {
            System.out.println((i + 1) + ". " + missions.get(i).getSummary());
            System.out.println("   " + missions.get(i).getDescription());
        }

        int choice = Utils.readInt(input, "Choose a mission number: ");

        if (choice < 1 || choice > missions.size()) {
            System.out.println("Invalid mission number.");
            return null;
        }
        return missions.get(choice - 1);
    }

    /**
     * Sends a character on a mission. The outcome is random, influenced by
     * the character's power, level, and subclass bonus. Health, XP, level,
     * score, and credits all change based on the result.
     */
    private void startMission() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }
        if (party.isEmpty()) {
            System.out.println("Your party is empty. Add a character first.");
            return;
        }

        Mission mission = selectMission();
        if (mission == null) {
            return;
        }

        Character hero = selectCharacter();
        if (hero == null) {
            return;
        }

        if (hero.isKnockedOut()) {
            System.out.println(hero.getName() + " is knocked out! Rest them first (menu option 8).");
            return;
        }

        Utils.printHeader("MISSION: " + mission.getTitle());
        System.out.println(hero.getType() + " " + hero.getName() + " heads out...");
        hero.performAction(); // each subclass behaves differently

        // Success chance: base 60% + power + level + subclass bonus - difficulty penalty
        int chance = 60 + hero.getPower() + (hero.getLevel() * 3)
                + hero.getSuccessBonus() - (mission.getDifficulty() * 10);
        chance = Math.max(10, Math.min(95, chance));
        System.out.println("Success chance: " + chance + "%");

        int roll = random.nextInt(100) + 1;
        boolean success = roll <= chance;
        int levelsGained;

        System.out.println();
        if (success) {
            int damage = hero.takeDamage(random.nextInt(mission.getDifficulty() * 5) + 1);

            mission.completeMission();
            player.recordMissionSuccess();
            player.addScore(mission.getXpReward());
            player.addCredits(mission.getCreditReward());
            levelsGained = hero.gainXp(mission.getXpReward());

            System.out.println("Victory!");
            System.out.println(hero.getName() + " took " + damage + " damage.");
            System.out.println("+" + mission.getXpReward() + " XP");
            System.out.println("+" + mission.getCreditReward() + " credits");
        } else {
            int damage = hero.takeDamage(mission.getDifficulty() * 8
                    + random.nextInt(mission.getDifficulty() * 5 + 1));
            int consolationXp = mission.getXpReward() / 4;
            levelsGained = hero.gainXp(consolationXp);

            System.out.println("Mission failed...");
            System.out.println(hero.getName() + " took " + damage + " damage.");
            System.out.println("+" + consolationXp + " XP (consolation)");
        }

        if (levelsGained > 0) {
            System.out.println("LEVEL UP! " + hero.getName() + " is now level "
                    + hero.getLevel() + " (power " + hero.getPower() + ", max HP "
                    + hero.getMaxHealth() + ").");
        }
        if (hero.isKnockedOut()) {
            System.out.println(hero.getName() + " has been knocked out!");
        }

        System.out.println();
        System.out.println("Health: " + hero.getHealth() + "/" + hero.getMaxHealth());
        System.out.println("XP: " + hero.getXp() + "/" + hero.getXpToNextLevel());
        System.out.println("Credits: " + player.getCredits());
        System.out.println("Score: " + player.getScore());
    }

    /**
     * Restores a character to full health for a credit cost.
     */
    private void restCharacter() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }
        if (party.isEmpty()) {
            System.out.println("Your party is empty. Add a character first.");
            return;
        }

        Character hero = selectCharacter();
        if (hero == null) {
            return;
        }

        if (hero.getHealth() == hero.getMaxHealth()) {
            System.out.println(hero.getName() + " is already at full health.");
            return;
        }

        if (!player.spendCredits(REST_COST)) {
            System.out.println("Not enough credits. Resting costs " + REST_COST
                    + " and you have " + player.getCredits() + ".");
            return;
        }

        hero.fullHeal();
        System.out.println(hero.getName() + " rests and recovers to full health ("
                + hero.getHealth() + "/" + hero.getMaxHealth() + ").");
        System.out.println("Credits remaining: " + player.getCredits());
    }

    /**
     * Displays overall progress: player stats, missions, and party status.
     */
    private void viewProgress() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PROGRESS REPORT");
        System.out.println("Player: " + player.getName());
        System.out.println("Score: " + player.getScore());
        System.out.println("Credits: " + player.getCredits());
        System.out.println("Missions won: " + player.getMissionsCompleted());

        System.out.println();
        System.out.println("--- Missions ---");
        for (Mission m : missions) {
            System.out.println(m.getSummary());
        }

        System.out.println();
        System.out.println("--- Party ---");
        if (party.isEmpty()) {
            System.out.println("No characters yet.");
        } else {
            for (Character c : party) {
                System.out.println(c.getSummary());
            }
        }
    }

    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
}