package Character;

public class Warrior extends Player {

    public Warrior(String name) {
        super(name, 120, 20, 10, 10);
    }

    @Override
    public void useSpecialAbility(Combatant target) {

        int damage = Math.max(
                1, getAttack() + 10 - target.getDefense());

        target.takeDamage(damage);

        System.out.println(getName() + " uses Shield Bash!");

        System.out.println(
                "Shield Bash deals " + damage + " damage!");
    }
}