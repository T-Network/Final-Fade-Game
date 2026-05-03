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
    public int getBaseDefense() {
        return baseDefence;
    }
}
