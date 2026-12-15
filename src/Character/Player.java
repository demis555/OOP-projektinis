package Character;

import Items.Inventory;

public abstract class Player extends GameCharacter implements AbilityUser {

    private int gold = 0;
    private int experience = 0;
    private final Inventory inventory = new Inventory();

    protected Player(String name, int maxHealth,
                     int attack, int defense, int evasion) {

        super(name, maxHealth, attack, defense, evasion);
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Gold cannot be negative.");
        }

        gold += amount;
    }

    public int getExperience() {
        return experience;
    }

    public void addExperience(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Experience cannot be negative.");
        }

        experience += amount;
    }

    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public abstract void useSpecialAbility(Combatant target);

    public String getClassName() {
        return getClass().getSimpleName();
    }
}