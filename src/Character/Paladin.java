package Character;

public class Paladin extends Player {

    public Paladin(String name) {
        super(name, 135, 18, 15, 8);
    }
    @Override
    public void useSpecialAbility() {
        System.out.println(getName() + " uses Holy Strike!");
    }
}