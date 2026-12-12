/**
 * Represents a mission or quest in the game.
 */
public class Mission {

    private String title;
    private boolean completed;
    private int difficulty;
    private int experienceReward;
    private int creditReward;

    public Mission(String title) {
        this(title, 5, 50, 40);
    }

    public Mission(String title, int difficulty, int experienceReward, int creditReward) {
        this.title = title;
        this.completed = false;
        this.difficulty = difficulty;
        this.experienceReward = experienceReward;
        this.creditReward = creditReward;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public int getCreditReward() {
        return creditReward;
    }

    public void completeMission() {
        completed = true;
    }
}
