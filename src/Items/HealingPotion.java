package Items;

import Character.Player;

public class HealingPotion extends Item {

    private static final int HEALING_AMOUNT = 30;

    public HealingPotion() {
        super("Healing Potion");
    }

    @Override
    public boolean use(Player player) {

        if (player.getHealth() >= player.getMaxHealth()) {
            return false;
        }

        int previousHealth = player.getHealth();

        player.heal(HEALING_AMOUNT);

        int restoredHealth = player.getHealth() - previousHealth;

        System.out.println(
                player.getName() + " uses a Healing Potion!");

        System.out.println(
                "Restored " + restoredHealth + " HP!");

        return true;
    }
}