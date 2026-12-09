/**
 * Represents an item that can be stored in the player's inventory.
 */
public class InventoryItem {

    private String name;
    private int quantity;

    public InventoryItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSummary() {
        return "Item: " + name + " | Quantity: " + quantity;
    }
}
