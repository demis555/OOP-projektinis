package Character;

public interface Combatant {

    String getName();

    int getAttack();

    int getDefense();

    int getEvasion();

    boolean isAlive();

    void takeDamage(int damage);
}