public class Enemy extends Character {
    private int xpReward;

    public Enemy (String name, int maxHealth, int baseAttack, int baseDefence, int xpReward) {
        super(name, maxHealth, baseAttack, baseDefence);
        this.xpReward = xpReward;
    }

    public int getXpReward() {
        return xpReward; 
    }
}
