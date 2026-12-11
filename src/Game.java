import java.util.Scanner;
import java.util.ArrayList;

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
    private boolean running;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        characters = new ArrayList<>();
        inventory = new ArrayList<>();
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
        System.out.println("9. Exit");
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
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
}
