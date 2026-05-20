public class GameManager {
    private static GameManager instance;
    private Player player;

    private GameManager() {
        player = new Player("Kai", 100, 25, 5);
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }

        return instance;
    }

    public void startGame() {
        EnemyFactory factory = new EnemyFactory();
        BattleSystem battleSystem = new BattleSystem();

        System.out.println("Game Starting...");
        System.out.println("Player created: " + player.getName());
        player.showStats();

        for (int floorNumber = 1; floorNumber <= 4; floorNumber++) {
            System.out.println("\n===== FLOOR " + floorNumber + " =====");

            for (int fightNumber = 1; fightNumber <= 3; fightNumber++) {
                System.out.println("Fight " + fightNumber);

                Enemy enemy = factory.createEnemy(floorNumber, fightNumber);
                battleSystem.startBattle(player, enemy);

                player.deactivateOverdrive();
                player.deactivateReapersCalling();

                if (!player.alive()) {
                    System.out.println("Game over. " + player.getName()
                            + " has fallen. Run the program again to restart (shortcut F5).");
                    return;
                }
            }

            System.out.println("\n===== FLOOR " + floorNumber + " BOSSROOM =====");

            Enemy boss = factory.createBoss(floorNumber);
            battleSystem.startBattle(player, boss);

            player.deactivateOverdrive();
            player.deactivateReapersCalling();

            if (!player.alive()) {
                System.out.println("Game over. " + player.getName() + " was defeated by the " + boss.getName()
                        + ". Run the program again to restart (shortcut F5).");
                return;
            }

            System.out.println(player.getName() + " cleared Floor " + floorNumber + "!");
            player.floorReset();
        }

        System.out.println("\nYou are VICTORIOUS! " + player.getName() + " has cleared the dungeon!");
    }
}