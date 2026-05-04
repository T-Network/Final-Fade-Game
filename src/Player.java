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
    public double getOverdriveMultiplier () {
        if (level >=6) {
            return 2.5;
        } else if (level >=4) {
            return 2.0;
        } else if (level >= 2) {
            return 1.5;
        }
        return 1.0;
    }
    public int getEffectiveAttack() {
        double multiplier = 1.0;

        if (overdriveActive) {
            multiplier = getOverdriveMultiplier();
        }
        if (reapersCallingActive) {
            multiplier = 3.5;
        }

        return (int) (getBaseAttack() * multiplier);
    }

    public void activateOverdrive() {
        if (!overdriveActive) {
            overdriveActive = true;
            System.out.println("Overdrive activated!");
        }
    }

    public void activateReapersCalling () {
        if (getHealth() <= getMaxHealth() * 0.1) {
            reapersCallingActive = true;
            System.out.println("REAPER'S CALLING ACTIVATED!");
        } else {
            System.out.println("Health too high activate Reaper's calling");
        }
    }

    public int useBlackMamba() {
        if (reapersCallingActive) {
            System.out.println("THE BLACK MAMBAAAAAAAA!!!!!!");
            return getEffectiveAttack() * 5;
        } else {
            System.out.println("This technique is only accessible during Reaper's Calling.");
            return 0;
        }
    }
   
}
