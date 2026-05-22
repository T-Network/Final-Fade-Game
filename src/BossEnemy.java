public class BossEnemy extends Enemy {
    private int attackCount;
    private int damageReduction;

    public BossEnemy(String name, int maxHealth, int baseAttack, int baseDefence, int xpReward) {
        super(name, maxHealth, baseAttack, baseDefence, xpReward);
        this.attackCount = 1;
        this.damageReduction = 0;
    }

    public BossEnemy(String name, int maxHealth, int baseAttack, int baseDefence, int xpReward, int attackCount,
            int damageReduction) {
        super(name, maxHealth, baseAttack, baseDefence, xpReward);
        this.attackCount = attackCount;
        this.damageReduction = damageReduction;
    }

    public int getAttackCount() {
        return attackCount;
    }

    public int getDamageReduction() {
        return damageReduction;
    }

    // Damage reduction ability
    @Override
    public void takeDamage(int damage) {
        int reducedDamage = Math.max(1, damage - damageReduction);
        super.takeDamage(reducedDamage);
    }
}
