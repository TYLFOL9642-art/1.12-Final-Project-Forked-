/**
 * A cyber character who specializes in breaking through digital defenses.
 */
public class Hacker extends Character {

    public Hacker(String name, int power) {
        super(name, power);
    }

    @Override
    public String getSummary() {
        return "Hacker: " + getName() + " | Power: " + getPower();
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " hacks into the system!");
    }
}
