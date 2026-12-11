/**
 * A fantasy character who specializes in combat.
 */
public class Warrior extends Character {

    public Warrior(String name, int power) {
        super(name, power);
    }

    @Override
    public String getSummary() {
        return "Warrior: " + getName() + " | Power: " + getPower();
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " performs a powerful sword strike!");
    }
}
