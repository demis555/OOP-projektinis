package Character;

public class Warrior extends Player {

    public Warrior(String name) {
        super(name, 120, 20, 10, 15);
    }
    @Override
    public void useSpecialAbility() {
        System.out.println(getName() + " uses Shield Bash!");
    }
}