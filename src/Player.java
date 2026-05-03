public class Player extends Character{
    private int level; 
    private int xp;
    private boolean overdriveActive; 
    private boolean reapersCallingActive; 
    
    public Player(String name, int maxHealth, int baseAttack, int basedefense) {
        super(name, maxHealth, baseAttack, basedefense);
        this.level = 1;
        this.xp = 0;
        this.overdriveActive = false;
        this.reapersCallingActive = false;
    }
    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public boolean isOverdriveActive() {
        return overdriveActive;
    }

    public boolean isReapersCallingActive() {
        return reapersCallingActive;
    }
   
}
