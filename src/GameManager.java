public class GameManager {
    private static GameManager instance;
    private Player player; 
    private GameManager() {
        player = new Player("Kai", 100, 25, 5);
        player.activateOverdrive();
        System.out.println("Attack with Overdrive: " + player.getEffectiveAttack());
        player.activateReapersCalling();

    }
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance; 
    }
    public void startGame() {
        System.out.println("Game Starting...");
        System.out.println("Player created: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("HP: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("Base Attack: " + player.getBaseAttack());
        System.out.println("Defence: " + player.getBaseDefense());
    }

    
    
}
