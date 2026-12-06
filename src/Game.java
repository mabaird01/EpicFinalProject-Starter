import java.util.ArrayList;
import java.util.Scanner;

/**
 * Controls the main game flow and menu system.
 *
 * Week 3: Added an ArrayList<Character> party that holds Warrior, Hacker,
 * and Explorer objects, plus menu options to add, view, and act with them.
 */
public class Game {

    private Scanner input;
    private Player player;
    private boolean running;

    // Polymorphism: one list holds every kind of Character subclass.
    private ArrayList<Character> party;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
        party = new ArrayList<>();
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
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Add Character");
        System.out.println("5. View Characters");
        System.out.println("6. Perform Character Action");
        System.out.println("7. Exit");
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
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
}