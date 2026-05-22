public class GameManager {
    private static GameManager instance;
    private Player player;
    //Main player stats
    private GameManager() {
        player = new Player("Asegun", 100, 25, 5);
    }
    //Game environment
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }

        return instance;
    }
    //Game start
    public void startGame() {
        EnemyFactory factory = new EnemyFactory();
        BattleSystem battleSystem = new BattleSystem();

        System.out.println("Game Starting...");

        System.out.println("""
                ==================================================
                                    FINAL FADE
                ==================================================

                *No one remembers when the gates first appeared.*

                *Only that humanity began to disappear soon after.*

                *The deeper the dungeon...*
                *the fewer who returned.*

                *Most hunters died forgotten.*

                *Others returned changed.*

                *But one name continued to climb.*

                *Asegun.*

                *And somewhere in the darkness...*

                *something began waiting for him.*

                ==================================================
                """);

        System.out.println("Player created: " + player.getName());
        player.showStats();
        //Level generator             
        for (int floorNumber = 1; floorNumber <= 5; floorNumber++) {
            System.out.println("\n===== FLOOR " + floorNumber + " =====");

            if (floorNumber == 5) {
                runBossGauntlet(factory, battleSystem);
                return;
            }

            for (int fightNumber = 1; fightNumber <= 3; fightNumber++) {
                System.out.println("\n\nFight " + fightNumber);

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


    }
    //Runs final level after all other levels are complete
    private void runBossGauntlet(EnemyFactory factory, BattleSystem battleSystem) {
        System.out.println("\n===== FINAL FLOOR: THE FINAL FADE =====");
        System.out.println("*There are no more ordinary enemies.*");
        System.out.println("*Only Rulers remain.*");

        player.Ascension();

        for (int bossNumber = 1; bossNumber <= 5; bossNumber++) {
            System.out.println("\n===== MONARCH " + bossNumber + " =====");

            Enemy boss = factory.createGauntletBoss(bossNumber);
            battleSystem.startBattle(player, boss);

            player.deactivateOverdrive();
            player.deactivateReapersCalling();
            //Ends if player dies
            if (!player.alive()) {
                System.out.println("Game over. " + player.getName()
                        + " was defeated in the FINAL FADE. Run the program again to restart (shortcut F5).");
                return;
            }

            System.out.println(player.getName() + " defeated " + boss.getName() + "!");

            if (bossNumber < 5) {
                player.floorReset();
                System.out.println("The next Monarch steps forward...");
            }
        }

        System.out.println("\nYou are VICTORIOUS! " + player.getName() + " conquered THE FINAL FADE!");
        player.showStats();

        System.out.println("\n*As the final Monarch falls, the dungeon goes silent.*");
        System.out.println("*For the first time, the darkness feels afraid.*");
        System.out.println("\n*Then a voice whispers from beneath the throne...*");
        System.out.println("*\"You were never meant to reach this far.\"*");
        System.out.println("\n*A deeper gate opens.*");
        System.out.println("*To be continued...*");
    }
}