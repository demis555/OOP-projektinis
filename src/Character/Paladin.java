package Character;

public class Paladin extends Player {

    public Paladin(String name) {
        super(name, 130, 18, 14, 8);
    }

    @Override
    public void useSpecialAbility(Combatant target) {

        int damage = Math.max(
                1, getAttack() + 5 - target.getDefense());

        target.takeDamage(damage);

        int previousHealth = getHealth();

        heal(15);

        int restoredHealth = getHealth() - previousHealth;

        System.out.println(getName() + " uses Holy Strike!");

        System.out.println(
                "Holy Strike deals " + damage + " damage!");

        System.out.println(
                "Restored " + restoredHealth + " HP!");
    }
}