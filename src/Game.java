import java.util.ArrayList;
import java.util.Scanner;

/**
 * Controls the main game flow and menu system.
 * Theme: The Library of Three Worlds.
 */
public class Game {

    private static final int MAX_PARTY_SIZE = 5;

    private Scanner input;
    private Player player;
    private boolean running;
    private boolean endingShown;
    private ArrayList<Adventure> adventures;

    public Game() {
        input = new Scanner(System.in);
        running = true;
        endingShown = false;

        // Polymorphism: parent references hold the three subclass adventures
        adventures = new ArrayList<>();
        adventures.add(new ForestAdventure());
        adventures.add(new KingdomAdventure());
        adventures.add(new SeaAdventure());
    }

    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");
        System.out.println("The Library of Three Worlds");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1: createPlayer(); break;
                case 2: viewPlayer(); break;
                case 3: recruitCompanion(); break;
                case 4: viewParty(); break;
                case 5: enterLibrary(); break;
                case 6: viewProgress(); break;
                case 7: exitGame(); break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }

        input.close();
    }

    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. View Player");
        System.out.println("3. Recruit Companion");
        System.out.println("4. View Party");
        System.out.println("5. Enter the Library");
        System.out.println("6. View Progress");
        System.out.println("7. Exit");
        System.out.println("================================");
    }

    /** Returns true if a player exists, otherwise prints a message. */
    private boolean requirePlayer() {
        if (player == null) {
            System.out.println("Create a player first.");
            return false;
        }
        return true;
    }

    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }

    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel() + " (XP: " + player.getXp()
                + "/" + (player.getLevel() * 100) + ")");
        System.out.println("Health: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("Score: " + player.getScore());
        System.out.println("Companions: " + player.getParty().size());
    }

    /** Adds a Warrior, Wizard, or Archer to the party (stored as Character references). */
    private void recruitCompanion() {
        if (!requirePlayer()) {
            return;
        }
        if (player.getParty().size() >= MAX_PARTY_SIZE) {
            System.out.println("Your party is full (" + MAX_PARTY_SIZE + " companions max).");
            return;
        }

        System.out.println();
        System.out.println("Choose a companion type:");
        System.out.println("1. Warrior (power 15)");
        System.out.println("2. Wizard  (power 12)");
        System.out.println("3. Archer  (power 10)");

        int choice = Utils.readIntInRange(input, "Enter your choice: ", 1, 3);
        String name = Utils.readNonEmptyString(input, "Enter companion name: ");

        Character companion;
        switch (choice) {
            case 1: companion = new Warrior(name); break;
            case 2: companion = new Wizard(name); break;
            default: companion = new Archer(name); break;
        }

        player.addPartyMember(companion);
        System.out.println(companion.getName() + " the " + companion.getRole() + " joined your party!");
    }

    private void viewParty() {
        if (!requirePlayer()) {
            return;
        }
        if (player.getParty().isEmpty()) {
            System.out.println("Your party is empty. Recruit a companion first.");
            return;
        }

        Utils.printHeader("YOUR PARTY");
        for (Character c : player.getParty()) {
            System.out.println(c.getSummary());
        }
        System.out.println("Total power: " + player.getTotalPartyPower());
    }

    /** The library is the hub where the player chooses one of three books. */
    private void enterLibrary() {
        if (!requirePlayer()) {
            return;
        }

        Utils.printHeader("THE LIBRARY OF THREE WORLDS");
        System.out.println("You step inside an ancient library. Dust floats through the golden light");
        System.out.println("as three mysterious books begin to glow.");
        System.out.println();
        System.out.println("Librarian: \"Welcome, " + player.getName() + ". These books hold three different");
        System.out.println("adventures. Choose wisely. Once you enter a story, your adventure begins!\"");

        boolean inLibrary = true;
        while (inLibrary) {
            System.out.println();
            for (int i = 0; i < adventures.size(); i++) {
                Adventure a = adventures.get(i);
                System.out.println((i + 1) + ". " + a.getTitle() + (a.isCompleted() ? "  [COMPLETED]" : ""));
            }
            System.out.println((adventures.size() + 1) + ". Leave the library");

            int choice = Utils.readIntInRange(input, "Which book will you choose? ", 1, adventures.size() + 1);

            if (choice == adventures.size() + 1) {
                inLibrary = false;
            } else {
                // Polymorphism: the correct subclass story runs
                adventures.get(choice - 1).startAdventure(player, input);
                checkEnding();
            }
        }
    }

    private void viewProgress() {
        if (!requirePlayer()) {
            return;
        }

        Utils.printHeader("PROGRESS");
        for (Adventure a : adventures) {
            System.out.println((a.isCompleted() ? "[X] " : "[ ] ") + a.getMission().getTitle());
        }
        System.out.println("Level " + player.getLevel() + " | Score " + player.getScore()
                + " | Health " + player.getHealth() + "/" + player.getMaxHealth());
    }

    private void checkEnding() {
        if (endingShown) {
            return;
        }
        for (Adventure a : adventures) {
            if (!a.isCompleted()) {
                return;
            }
        }
        endingShown = true;
        Utils.printHeader("THE LIBRARY IS YOURS!");
        System.out.println("You mastered all three worlds, " + player.getName() + "!");
        System.out.println("Final score: " + player.getScore() + " | Level: " + player.getLevel());
    }

    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
}