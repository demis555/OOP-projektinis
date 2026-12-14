package app;

import Character.AbilityUser;
import Character.Combatant;

import java.util.Random;

/*
  Default combat rules (damage, dodging, counterattacks, escaping).
  It does not read input or run menus - that is GameController's job.
 */
public class CombatSystem implements CombatRules {

    private static final int COUNTER_CHANCE = 40;
    private static final int ESCAPE_CHANCE = 50;

    private final Random random;

    public CombatSystem(Random random) {
        this.random = random;
    }

    @Override
    public void playerAttack(Combatant attacker, Combatant target) {

        if (dodges(target.getEvasion())) {
            System.out.println(target.getName() + " dodges your attack!");
            return;
        }

        int damage = Math.max(1, attacker.getAttack() - target.getDefense());

        target.takeDamage(damage);

        System.out.println(attacker.getName()
                + " deals " + damage + " damage to "
                + target.getName() + "!");
    }

    @Override
    public void useSpecialAbility(AbilityUser user, Combatant target) {

        if (dodges(target.getEvasion())) {
            System.out.println(target.getName() + " dodges your special ability!");
            return;
        }

        user.useSpecialAbility(target);
    }

    @Override
    public boolean enemyAttack(Combatant attacker, Combatant target, boolean defending) {

        if (dodges(target.getEvasion())) {
            System.out.println(target.getName() + " evades the attack!");
            return false;
        }

        int damage = Math.max(1, attacker.getAttack() - target.getDefense());

        if (defending) {
            damage = (damage + 1) / 2;
        }

        target.takeDamage(damage);

        System.out.println(attacker.getName()
                + " deals " + damage + " damage to "
                + target.getName() + "!");

        return true;
    }

     // 40% chance to counterattack after defending against a hit.
    @Override
    public void tryCounterAttack(Combatant defender, Combatant attacker) {

        if (random.nextInt(100) >= COUNTER_CHANCE) {
            System.out.println(defender.getName() + " fails to find an opening!");
            return;
        }

        int damage = Math.max(
                1, (defender.getAttack() - attacker.getDefense()) / 2);

        attacker.takeDamage(damage);

        System.out.println(defender.getName()
                + " counterattacks for " + damage + " damage!");
    }

    @Override
    public boolean tryEscape(Combatant escaper, Combatant blocker) {

        System.out.println(escaper.getName() + " attempts to escape!");

        if (random.nextInt(100) < ESCAPE_CHANCE) {
            System.out.println("Escape successful!");
            return true;
        }

        System.out.println("Escape failed! " + blocker.getName()
                + " blocks your way!");

        return false;
    }

    private boolean dodges(int evasion) {
        return random.nextInt(100) < evasion;
    }
}