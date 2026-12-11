import java.util.ArrayList;

/**
 * Represents the player in the game.
 * Tracks health, XP, score, level, and the party of companions.
 */
public class Player {

    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int xp;
    private int score;
    private ArrayList<Character> party;

    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.maxHealth = 100;
        this.health = maxHealth;
        this.xp = 0;
        this.score = 0;
        this.party = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getXp() { return xp; }
    public int getScore() { return score; }
    public ArrayList<Character> getParty() { return party; }

    public void setName(String name) { this.name = name; }
    public void setLevel(int level) { this.level = level; }

    public boolean isAlive() { return health > 0; }

    public void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    public void addScore(int points) {
        score += points;
    }

    /** Adds XP and levels up every (level * 100) XP. */
    public void addXp(int amount) {
        xp += amount;
        while (xp >= level * 100) {
            xp -= level * 100;
            level++;
            maxHealth += 10;
            health = maxHealth;
            System.out.println("*** LEVEL UP! You are now level " + level + ". Health restored. ***");
        }
    }

    /** Called after defeat: restores at least half of max health. */
    public void restoreAfterDefeat() {
        health = Math.max(health, maxHealth / 2);
    }

    public void addPartyMember(Character member) {
        party.add(member);
    }

    public int getTotalPartyPower() {
        int total = 0;
        for (Character c : party) {
            total += c.getPower();
        }
        return total;
    }
}