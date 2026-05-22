public class Player extends Character {
    private int level;
    private int xp;
    private boolean overdriveActive;
    private boolean reapersCallingActive;

    public Player(String name, int maxHealth, int baseAttack, int baseDefence) {
        super(name, maxHealth, baseAttack, baseDefence);
        this.level = 1;
        this.xp = 0;
        this.overdriveActive = false;
        this.reapersCallingActive = false;
    }

    // Show stats of player
    public void showStats() {
        System.out.println(getName() + " | Level " + level + " | XP " + xp + "/" + levelReq()
                + " | HP " + getHealth() + "/" + getMaxHealth()
                + " | Attack " + getBaseAttack()
                + " | Defence " + getBaseDefence());
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    // Increases XP of player
    public void xpGain(int amount) {
        xp += amount;
        System.out.println("\n" + getName() + " gained " + amount + " XP.");
        // Player levels up if requirement is met
        if (xp >= levelReq()) {
            levelUp();
        }
    }

    // The requirement to level up
    private int levelReq() {
        return level * 50;
    }

    // The stat increases that the player gets for levelling up
    private void levelUp() {
        xp = 0;
        level++;
        increaseMaxHealth(25);
        increaseBaseAttack(5);
        increaseBaseDefence(2);

        System.out.println("\nLEVEL UP! " + getName() + " reached Level " + level +
                " | Max HP +25 | Attack +5 | Defence +2");

        if (level == 2) {
            System.out.println("Overdrive unlocked: boosts attack based on level.");
        }
    }

    public boolean isOverdriveActive() {
        return overdriveActive;
    }

    public boolean isReapersCallingActive() {
        return reapersCallingActive;
    }

    // The increase in overdrive strength as player levels up
    public double getOverdriveMultiplier() {
        if (level >= 6) {
            return 2.5;
        } else if (level >= 4) {
            return 2.0;
        } else if (level >= 2) {
            return 1.5;
        }
        return 1.0;
    }

    // Final attack power for the player with all boosts and transformatiosn applied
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

    // Checks if player has met requirement to use overdrive
    public boolean canUseOverdrive() {
        return level >= 2 && !overdriveActive;
    }

    // Checks if overdrive is already active and responds
    public void activateOverdrive() {
        if (overdriveActive) {
            System.out.println("Overdrive is already active.");
            return;
        }
        if (level < 2) {
            System.out.println("Overdrive not unlocked yet");
            return;
        }

        overdriveActive = true;
        System.out.println("""
                *Asegun closes his eyes.*

                *"I must push through..."*

                *"Focus..."*

                *"GIVE ME MORE!"*

                *OVERDRIVE ACTIVATED!*
                """);
    }

    public void deactivateOverdrive() {
        if (overdriveActive) {
            overdriveActive = false;
            System.out.println("Overdrive has faded.");
        }
    }

    // The requirement for using Reaper's calling
    public boolean canUseReapersCalling() {
        return getHealth() <= getMaxHealth() * 0.3 && !reapersCallingActive;
    }

    public void activateReapersCalling() {
        if (getHealth() <= getMaxHealth() * 0.3) {
            reapersCallingActive = true;
            System.out.println("""

                    *A cold voice whispers from the darkness...*

                    *"Your life ends here."*

                    *Asegun grits his teeth.*

                    *"No..."*

                    *"I'M NOT DONE YET!"*

                    *REAPER'S CALLING ACTIVATED!*
                    """);
        } else {
            System.out.println("Health too high activate Reaper's calling");
        }
    }

    public void deactivateReapersCalling() {
        if (reapersCallingActive) {
            reapersCallingActive = false;
            System.out.println("""

                    *The Reaper's voice fades into silence...*

                    *Asegun falls to one knee.*

                    *"...this power..."*

                    *"...where is it going?"*

                    *The darkness slowly leaves his body.*
                    """);
        }
    }

    // Allows Black Mamba move to be used only while Reaper's calling is active
    public int useBlackMamba() {
        if (reapersCallingActive) {
            System.out.println("""

                    *Asegun forces every remaining fragment of his life force into one final strike...*

                    *THE BLACK MAMBAAAAAAAA!!!!!!*
                    """);
            return getEffectiveAttack() * 5;
        } else {
            System.out.println("This technique is only accessible during Reaper's Calling.");
            return 0;
        }
    }

    // Resets all stats to max after every floor
    public void floorReset() {
        setHealth(getMaxHealth());
        System.out.println(getName() + " activated Full Recovery. All stats are refreshed.");
    }

    // The boost applied to player before The Final Fade
    public void Ascension() {
        increaseMaxHealth(200);
        increaseBaseAttack(10);
        increaseBaseDefence(5);
        setHealth(getMaxHealth());

        System.out.println("""

                *The deeper Asegun walks into the Final Fade...*

                *the more the darkness begins to recognise him.*

                *Power flows into his body.*

                DIVINE ASCENSION
                """);
        System.out.println("Max HP +200 | Attack +10 | Defence +5");
        showStats();
    }

}
