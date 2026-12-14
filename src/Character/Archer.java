package Character;

public class Archer extends Player {

    public Archer(String name) {
        super(name, 90, 25, 6, 25);
    }

    @Override
    public void useSpecialAbility(Combatant target) {

        int damage = Math.max(
                1, getAttack() + 8 - target.getDefense() / 2);

        target.takeDamage(damage);

        System.out.println(getName() + " fires a Piercing Shot!");

        System.out.println(
                "Piercing Shot deals " + damage + " damage!");
    }
}