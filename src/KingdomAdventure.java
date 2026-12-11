import java.util.Scanner;

/** Book 2: an abandoned kingdom. Companions are needed to get past obstacles. */
public class KingdomAdventure extends Adventure {

    private static final int SHADOW_LORD_POWER = 40;

    // Each obstacle: description, role needed
    private static final String[][] OBSTACLES = {
        {"The iron gate is sealed shut. It must be smashed open.", "Warrior"},
        {"A cursed fog hides the courtyard. Only magic can clear it.", "Wizard"},
        {"A guard on the high tower must be stopped from afar.", "Archer"}
    };

    public KingdomAdventure() {
        super("The Lost Kingdom");
    }

    @Override
    public void startAdventure(Player player, Scanner input) {
        super.startAdventure(player, input);
        System.out.println("Welcome to the lost kingdom! A powerful enemy, the Shadow Lord, rules the castle.");

        if (player.getParty().isEmpty()) {
            System.out.println("You cannot do this alone. Recruit companions from the main menu first.");
            return;
        }

        for (String[] obstacle : OBSTACLES) {
            System.out.println();
            System.out.println(obstacle[0]);
            boolean cleared = false;

            while (!cleared) {
                Character helper = chooseCompanion(player, input);
                if (helper.getRole().equals(obstacle[1])) {
                    System.out.println(helper.performAction());
                    System.out.println("The obstacle is cleared!");
                    reward(player, 25, 30);
                    cleared = true;
                } else {
                    System.out.println(helper.getName() + " the " + helper.getRole()
                            + " is the wrong fit and gets hurt! -15 health.");
                    player.takeDamage(15);
                    System.out.println("Health: " + player.getHealth());
                    if (!player.isAlive()) {
                        handleDefeat(player);
                        return;
                    }
                }
            }
        }

        fightShadowLord(player);
    }

    /** The final battle depends on total party power plus the player's level. */
    private void fightShadowLord(Player player) {
        int total = player.getTotalPartyPower() + player.getLevel() * 5;
        System.out.println();
        System.out.println("The Shadow Lord rises from his throne! (Needs " + SHADOW_LORD_POWER
                + " power, your team has " + total + ")");

        for (Character c : player.getParty()) {
            System.out.println(c.performAction());
        }

        if (total >= SHADOW_LORD_POWER) {
            completeAdventure(player, 100, 200, "The Shadow Lord is defeated! The kingdom is free!");
        } else {
            System.out.println("The Shadow Lord is too strong. You lose 30 health and retreat.");
            player.takeDamage(30);
            if (!player.isAlive()) {
                handleDefeat(player);
            } else {
                System.out.println("Recruit more companions and return. Health: " + player.getHealth());
            }
        }
    }
}
