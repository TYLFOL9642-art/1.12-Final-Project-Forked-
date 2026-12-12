import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

/**
 * Controls the main game flow and menu system.
 *
 * Student Notes:
 * - This class handles the main menu and user choices.
 * - You will expand this class throughout the project.
 * - Keep major game flow here, and move detailed logic into other classes later.
 */
public class Game {

    private Scanner input;
    private Player player;
    private ArrayList<Character> characters;
    private ArrayList<InventoryItem> inventory;
    private ArrayList<Mission> missions;
    private int missionsCompleted;
    private boolean running;
    private Random random;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        characters = new ArrayList<>();
        inventory = new ArrayList<>();
        missions = new ArrayList<>();
        missions.add(new Mission("Explore the Cave", 5, 50, 40));
        missions.add(new Mission("Defend the Outpost", 8, 75, 60));
        missions.add(new Mission("Recover the Artifact", 12, 100, 80));
        missionsCompleted = 0;
        random = new Random();
        running = true;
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
                    addCharacter();
                    break;
                case 4:
                    viewCharacters();
                    break;
                case 5:
                    performCharacterActions();
                    break;
                case 6:
                    addInventoryItem();
                    break;
                case 7:
                    viewInventory();
                    break;
                case 8:
                    viewPlayer();
                    break;
                case 9:
                    startMission();
                    break;
                case 10:
                    viewProgress();
                    break;
                case 11:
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
        System.out.println("3. Add Character");
        System.out.println("4. View Characters");
        System.out.println("5. Perform Character Actions");
        System.out.println("6. Add Inventory Item");
        System.out.println("7. View Inventory");
        System.out.println("8. View Player");
        System.out.println("9. Start Mission");
        System.out.println("10. View Progress");
        System.out.println("11. Exit");
        System.out.println("================================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null && player.getHealth() > 0) {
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
     * Creates a character and stores it in the character collection.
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
        int power = Utils.readInt(input, "Enter character power: ");

        if (power < 0) {
            System.out.println("Power cannot be negative.");
            return;
        }

        Character character;
        switch (type) {
            case 1:
                character = new Warrior(name, power);
                break;
            case 2:
                character = new Hacker(name, power);
                break;
            case 3:
                character = new Explorer(name, power);
                break;
            default:
                return;
        }

        characters.add(character);
        System.out.println(character.getSummary() + " added successfully.");
    }

    /**
     * Displays all characters stored in the collection.
     */
    private void viewCharacters() {
        Utils.printHeader("CHARACTERS");

        if (characters.isEmpty()) {
            System.out.println("No characters have been added yet.");
            return;
        }

        for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i).getSummary());
        }
    }

    /**
     * Runs each stored character's overridden action through its parent reference.
     */
    private void performCharacterActions() {
        Utils.printHeader("CHARACTER ACTIONS");

        if (characters.isEmpty()) {
            System.out.println("Add a character before performing actions.");
            return;
        }

        for (Character character : characters) {
            character.performAction();
        }
    }

    /**
     * Creates an inventory item and stores it in the inventory collection.
     */
    private void addInventoryItem() {
        String name = Utils.readNonEmptyString(input, "Enter item name: ");
        int quantity = Utils.readInt(input, "Enter item quantity: ");

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        for (InventoryItem item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.setQuantity(item.getQuantity() + quantity);
                System.out.println("Inventory updated: " + item.getSummary());
                return;
            }
        }

        InventoryItem item = new InventoryItem(name, quantity);
        inventory.add(item);
        System.out.println("Inventory item added successfully.");
    }

    /**
     * Displays all inventory items stored in the collection.
     */
    private void viewInventory() {
        Utils.printHeader("INVENTORY");

        if (inventory.isEmpty()) {
            System.out.println("The inventory is empty.");
            return;
        }

        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i).getSummary());
        }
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
        System.out.println("Experience: " + player.getExperience());
        System.out.println("Health: " + player.getHealth());
        System.out.println("Credits: " + player.getCredits());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    /**
     * Starts a mission and updates the player's state based on the outcome.
     */
    private void startMission() {
        if (player == null) {
            System.out.println("Create a player before starting a mission.");
            return;
        }
        if (player.getHealth() == 0) {
            System.out.println("Your player has no health remaining. Create a new player to continue.");
            return;
        }
        if (characters.isEmpty()) {
            System.out.println("Add a character before starting a mission.");
            return;
        }

        Utils.printHeader("AVAILABLE MISSIONS");
        for (int i = 0; i < missions.size(); i++) {
            Mission mission = missions.get(i);
            String status = mission.isCompleted() ? "Completed" : "Available";
            System.out.println((i + 1) + ". " + mission.getTitle()
                    + " | Difficulty: " + mission.getDifficulty() + " | " + status);
        }

        int choice = Utils.readInt(input, "Choose a mission: ");
        if (choice < 1 || choice > missions.size()) {
            System.out.println("Invalid mission choice.");
            return;
        }

        Mission mission = missions.get(choice - 1);
        if (mission.isCompleted()) {
            System.out.println("That mission has already been completed.");
            return;
        }

        viewCharacters();
        int characterChoice = Utils.readInt(input, "Choose a character: ");
        if (characterChoice < 1 || characterChoice > characters.size()) {
            System.out.println("Invalid character choice.");
            return;
        }

        Character character = characters.get(characterChoice - 1);
        Utils.printHeader("MISSION: " + mission.getTitle());
        character.performAction();

        int missionScore = character.getPower() + random.nextInt(7);
        if (missionScore >= mission.getDifficulty()) {
            mission.completeMission();
            missionsCompleted++;
            player.addExperience(mission.getExperienceReward());
            player.addCredits(mission.getCreditReward());
            player.updateHealth(-15);

            System.out.println("Victory!");
            System.out.println("+" + mission.getExperienceReward() + " XP");
            System.out.println("+" + mission.getCreditReward() + " Credits");
        } else {
            player.updateHealth(-25);
            System.out.println("Defeat.");
            System.out.println("No mission rewards were earned.");
        }

        System.out.println("Health: " + player.getHealth());
        System.out.println("Credits: " + player.getCredits());
        System.out.println("Experience: " + player.getExperience());
        System.out.println("Level: " + player.getLevel());
    }

    /**
     * Displays mission and player progress.
     */
    private void viewProgress() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("GAME PROGRESS");
        System.out.println("Player: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Experience: " + player.getExperience());
        System.out.println("Health: " + player.getHealth());
        System.out.println("Credits: " + player.getCredits());
        System.out.println("Missions Completed: " + missionsCompleted + " / " + missions.size());
        if (missionsCompleted == missions.size()) {
            System.out.println("Congratulations! All missions are complete.");
        }

        for (Mission mission : missions) {
            System.out.println("- " + mission.getTitle() + ": "
                    + (mission.isCompleted() ? "Completed" : "Incomplete"));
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
