package Character;

public class Archer extends Player {

    public Archer(String name) {
        super(name, 100, 25, 8, 30);
    }
    @Override
    public void useSpecialAbility() {
        System.out.println(getName() + " fires a Piercing Shot!");
    }
}