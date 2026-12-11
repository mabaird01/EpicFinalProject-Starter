import java.util.ArrayList;
import java.util.Scanner;

/** Book 3: an underwater kingdom where sea creatures are disappearing. */
public class SeaAdventure extends Adventure {

    public SeaAdventure() {
        super("The Mystery of the Hidden Sea");
    }

    @Override
    public void startAdventure(Player player, Scanner input) {
        super.startAdventure(player, input);
        System.out.println("Welcome to the hidden sea! Sea creatures are vanishing from the underwater");
        System.out.println("kingdom, and you must investigate to restore balance to the ocean.");

        ArrayList<Creature> creatures = new ArrayList<>();
        creatures.add(new Shark("Razor"));
        creatures.add(new Mermaid("Coral"));
        creatures.add(new Turtle("Old Shell"));

        if (runCreatureEncounters(player, input, creatures)) {
            completeAdventure(player, 50, 100, "The missing creatures return. The ocean is in balance again!");
        } else {
            handleDefeat(player);
        }
    }
}
