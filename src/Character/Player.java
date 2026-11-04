package Character;

public abstract class Player extends GameCharacter {

    protected Player(String name, int maxHealth, int attack, int defense, int evasion) {
        super(name, maxHealth, attack, defense, evasion);
    }

    public String getClassName() {
        return this.getClass().getSimpleName();
    }

    public abstract void useSpecialAbility();


    private int gold = 0;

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
}