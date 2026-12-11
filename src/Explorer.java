/**
 * A space character who specializes in discovering new places.
 */
public class Explorer extends Character {

    public Explorer(String name, int power) {
        super(name, power);
    }

    @Override
    public String getSummary() {
        return "Explorer: " + getName() + " | Power: " + getPower();
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " discovers an artifact on a distant world!");
    }
}
