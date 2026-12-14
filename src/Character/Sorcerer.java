package Character;

public class Sorcerer extends Player {

    public Sorcerer(String name) {
        super(name, 80, 30, 5, 15);
    }

    @Override
    public void useSpecialAbility(Combatant target) {

        int damage = Math.max(
                1, getAttack() + 15 - target.getDefense() / 2);

        target.takeDamage(damage);

        System.out.println(getName() + " casts Arcane Blast!");

        System.out.println(
                "Arcane Blast deals " + damage + " damage!");
    }
}