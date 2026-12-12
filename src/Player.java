/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Player {

    private String name;
    private int level;
    private int experience;
    private int health;
    private int credits;
    private GameMode gameMode;

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.experience = 0;
        this.health = 100;
        this.credits = 50;
        this.gameMode = null;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public int getHealth() {
        return health;
    }

    public int getCredits() {
        return credits;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void addExperience(int amount) {
        if (amount > 0) {
            experience += amount;
            level = 1 + (experience / 100);
        }
    }

    public void updateHealth(int amount) {
        health += amount;
        if (health < 0) {
            health = 0;
        } else if (health > 100) {
            health = 100;
        }
    }

    public void addCredits(int amount) {
        credits += amount;
        if (credits < 0) {
            credits = 0;
        }
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }
}
