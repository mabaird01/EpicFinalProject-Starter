/**
 * Parent class for every character in the game.
 *
 * Week 3: base of the inheritance hierarchy (Warrior, Hacker, Explorer).
 * Week 4: characters now track health, XP and level so missions can
 * change their state.
 *
 * Note: this class shares its name with java.lang.Character. Inside this
 * project, "Character" always refers to this class.
 */
public class Character {

    private String name;
    private int power;
    private int health;
    private int maxHealth;
    private int xp;
    private int level;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
        this.maxHealth = 100;
        this.health = maxHealth;
        this.xp = 0;
        this.level = 1;
    }

    // ---------- Getters and setters ----------

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getXp() {
        return xp;
    }

    public int getLevel() {
        return level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    // ---------- State changes (Week 4) ----------

    public boolean isKnockedOut() {
        return health <= 0;
    }

    /** XP needed to reach the next level. */
    public int getXpToNextLevel() {
        return level * 100;
    }

    /**
     * Reduces health (never below 0). Subclasses may override to change
     * how much damage is actually taken.
     *
     * @return the damage actually taken
     */
    public int takeDamage(int amount) {
        int actual = Math.min(amount, health);
        health -= actual;
        return actual;
    }

    /** Restores health to full. */
    public void fullHeal() {
        health = maxHealth;
    }

    /**
     * Adds XP and levels up as many times as the XP allows.
     * Each level raises power by 1 and max health by 10, and heals fully.
     *
     * @return the number of levels gained
     */
    public int gainXp(int amount) {
        xp += amount;
        int levelsGained = 0;

        while (xp >= getXpToNextLevel()) {
            xp -= getXpToNextLevel();
            level++;
            power++;
            maxHealth += 10;
            health = maxHealth;
            levelsGained++;
        }
        return levelsGained;
    }

    /**
     * Bonus percentage added to mission success chance.
     * Subclasses override this with their own strengths.
     */
    public int getSuccessBonus() {
        return 0;
    }

    // ---------- Polymorphic behavior ----------

    /** The character's role, shown in summaries. Subclasses override this. */
    public String getType() {
        return "Character";
    }

    /** Performs the character's action. Subclasses override this. */
    public void performAction() {
        System.out.println(name + " stands ready, waiting for orders.");
    }

    public String getSummary() {
        return getType() + ": " + name
                + " | Lv " + level
                + " | HP: " + health + "/" + maxHealth
                + " | XP: " + xp + "/" + getXpToNextLevel()
                + " | Power: " + power
                + (isKnockedOut() ? " | KNOCKED OUT" : "");
    }
}