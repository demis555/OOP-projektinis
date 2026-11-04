package Character;

public class Sorcerer extends Player {

    public Sorcerer(String name) {
        super(name, 80, 30, 5, 20);
    }
    @Override
    public void useSpecialAbility() {
        System.out.println(getName() + " casts Crystal Barrage!");
    }
}