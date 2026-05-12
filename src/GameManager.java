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
        System.out.println("Defence: " + player.getBaseDefence());
        Enemy goblin = new Enemy("Goblin", 50, 10, 2, 20);

        System.out.println("Enemy: " + goblin.getName());
        System.out.println("Enemy HP: " + goblin.getHealth());
        System.out.println("Enemy Attack: " + goblin.getBaseAttack());
        System.out.println("XP Reward: " + goblin.getXpReward());
        

        EnemyFactory factory = new EnemyFactory();

        Enemy floorOneEnemy = factory.createEnemy(1,1);
        Enemy floorOneBoss = factory.createBoss(1);

        System.out.println("Factory enemy: " + floorOneEnemy.getName());
        System.out.println("Factory boss: " + floorOneBoss.getName());

    
    }
}
