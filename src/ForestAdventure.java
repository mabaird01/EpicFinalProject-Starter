import java.util.ArrayList;
import java.util.Scanner;

/** Book 1: creatures in an enchanted forest. */
public class ForestAdventure extends Adventure {

    public ForestAdventure() {
        super("The Forest of Forgotten Creatures");
    }

    @Override
    public void startAdventure(Player player, Scanner input) {
        super.startAdventure(player, input);
        System.out.println("Welcome to the enchanted forest! The forest guardian begs you to restore peace");
        System.out.println("among the wolves, dragons, and elves who live here.");

        ArrayList<Creature> creatures = new ArrayList<>();
        creatures.add(new Wolf("Grey Fang"));
        creatures.add(new Elf("Lirael"));
        creatures.add(new Dragon("Ember"));

        if (runCreatureEncounters(player, input, creatures)) {
            completeAdventure(player, 50, 100, "The forest guardian smiles. Peace returns to the woods!");
        } else {
            handleDefeat(player);
        }
    }
}
