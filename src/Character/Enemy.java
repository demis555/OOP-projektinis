package Character;

public abstract class Enemy extends GameCharacter {

    private final int experienceReward;
    private final int goldReward;

    protected Enemy(String name, int maxHealth, int attack, int defense, int evasion, int experienceReward, int goldReward) {

        super(name, maxHealth, attack, defense, evasion);

        this.experienceReward = experienceReward;
        this.goldReward = goldReward;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public int getGoldReward() {
        return goldReward;
    }
}