public class Character {
    private String name;
    private int health;
    private int maxHealth;
    private int baseAttack;
    private int baseDefence;

    public Character(String name, int maxHealth, int baseAttack, int baseDefence) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.baseAttack = baseAttack;
        this.baseDefence = baseDefence;
    }

    // Show stats of entities
    public void showStats() {
        System.out.println(getName()
                + " | HP " + getHealth() + "/" + getMaxHealth()
                + " | Attack " + getBaseAttack()
                + " | Defence " + getBaseDefence());
    }

    public boolean alive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getBaseDefence() {
        return baseDefence;
    }

    // Damage system
    public void takeDamage(int incomingDamage) {
        int finalDamage = incomingDamage - baseDefence;

        if (finalDamage < 1) {
            finalDamage = 1;
        }

        health -= finalDamage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " took " + finalDamage + " damage.");
    }

    protected void setHealth(int newHealth) {
        if (newHealth < 0) {
            health = 0;
        } else if (newHealth > maxHealth) {
            health = maxHealth;
        } else {
            health = newHealth;
        }
    }

    protected void increaseMaxHealth(int amount) {
        maxHealth += amount;
        health += amount;
    }

    protected void increaseBaseAttack(int amount) {
        baseAttack += amount;
    }

    protected void increaseBaseDefence(int amount) {
        baseDefence += amount;
    }

}
