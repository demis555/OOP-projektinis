package app;

import Character.AbilityUser;
import Character.Combatant;

public interface CombatRules {

    void playerAttack(Combatant attacker, Combatant target);

    void useSpecialAbility(AbilityUser user, Combatant target);


    // @return true if the attack hit

    boolean enemyAttack(Combatant attacker, Combatant target, boolean defending);

    void tryCounterAttack(Combatant defender, Combatant attacker);


    // @return true if the escape succeeded

    boolean tryEscape(Combatant escaper, Combatant blocker);
}