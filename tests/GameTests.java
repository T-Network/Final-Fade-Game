package tests;
/* 

import src.BattleSystem;
import src.BossEnemy;
import src.Character;
import src.Enemy;
import src.EnemyFactory;
import src.GameManager;
import src.Main;
import src.Player;
*/

import BossEnemy;
import Enemy;
import EnemyFactory;
import Player;

public class GameTests {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("===== RUNNING GAME TESTS =====\n");

        testPlayerTakesDamage();
        testNormalAttackDamage();
        testOverdriveBonus();
        testReapersCallingBonus();
        testBlackMambaDamage();
        testLevelUpProgression();
        testBossDamageReduction();
        testBossMultiAttack();
        testEnemyFactoryFinalBoss();

        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + testsPassed);
        System.out.println("Failed: " + testsFailed);

        if (testsFailed == 0) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("Some tests failed. Check the output above.");
        }
    }

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + testName);
            testsPassed++;
        } else {
            System.out.println("[FAIL] " + testName);
            testsFailed++;
        }
    }

    private static void testPlayerTakesDamage() {
        Player player = new Player("Asegun", 100, 25, 5);

        player.takeDamage(30);

        check("Player defence reduces incoming damage",
                player.getHealth() == 75);
    }

    private static void testNormalAttackDamage() {
        Player player = new Player("Asegun", 100, 25, 5);

        check("Normal attack uses base attack",
                player.getEffectiveAttack() == 25);
    }

    private static void testOverdriveBonus() {
        Player player = new Player("Asegun", 100, 25, 5);

        player.xpGain(50); // Level 2 unlocks Overdrive
        player.activateOverdrive();

        check("Overdrive increases effective attack",
                player.getEffectiveAttack() == 45);
    }

    private static void testReapersCallingBonus() {
        Player player = new Player("Asegun", 100, 25, 5);

        player.takeDamage(80); // HP should now be low enough
        player.activateReapersCalling();

        check("Reaper's Calling increases attack using 3.5 multiplier",
                player.getEffectiveAttack() == 87);
    }

    private static void testBlackMambaDamage() {
        Player player = new Player("Asegun", 100, 25, 5);

        int damageWithoutRC = player.useBlackMamba();

        player.takeDamage(80);
        player.activateReapersCalling();

        int damageWithRC = player.useBlackMamba();

        check("Black Mamba cannot be used without Reaper's Calling",
                damageWithoutRC == 0);

        check("Black Mamba deals huge damage during Reaper's Calling",
                damageWithRC == 435);
    }

    private static void testLevelUpProgression() {
        Player player = new Player("Asegun", 100, 25, 5);

        player.xpGain(50);

        check("Player levels up after enough XP",
                player.getLevel() == 2);

        check("Level up increases max health",
                player.getMaxHealth() == 125);

        check("Level up increases attack",
                player.getBaseAttack() == 30);

        check("Level up increases defence",
                player.getBaseDefence() == 7);
    }

    private static void testBossDamageReduction() {
        BossEnemy boss = new BossEnemy("Test Boss", 500, 50, 20, 100, 1, 20);

        boss.takeDamage(100);

        check("Boss damage reduction reduces incoming damage",
                boss.getHealth() == 440);
    }

    private static void testBossMultiAttack() {
        BossEnemy boss = new BossEnemy("Triple Attack Boss", 500, 60, 20, 100, 3, 0);

        check("Boss attack count is stored correctly",
                boss.getAttackCount() == 3);
    }

    private static void testEnemyFactoryFinalBoss() {
        EnemyFactory factory = new EnemyFactory();

        Enemy finalBoss = factory.createGauntletBoss(5);

        check("EnemyFactory creates final gauntlet boss",
                finalBoss.getName().equals("The Last Enemy of Mankind"));
    }
}
