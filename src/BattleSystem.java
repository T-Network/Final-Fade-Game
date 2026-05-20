import java.util.Scanner;

public class BattleSystem {

    private Scanner scanner = new Scanner(System.in);

    public void startBattle(Player player, Enemy enemy) {
        System.out.println("\n\nBattle Started: " + player.getName() + " vs " + enemy.getName());
        System.out.println("\nEnemy Stats:");
        enemy.showStats();

        while (player.alive() && enemy.alive()) {
            playerTurn(player, enemy);

            if (!enemy.alive()) {
                System.out.println(enemy.getName() + " defeated!");
                player.xpGain(enemy.getXpReward());
                break;
            }

            int attackCount = 1;

            if (enemy instanceof BossEnemy) {
                attackCount = ((BossEnemy) enemy).getAttackCount();
            }

            for (int i = 1; i <= attackCount; i++) {
                int enemyDamage = enemy.getBaseAttack();
                System.out.println(enemy.getName() + " attacks for " + enemyDamage);
                player.takeDamage(enemyDamage);

                if (!player.alive()) {
                    break;
                }
            }

            System.out.println("\n" + player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());
            System.out.println(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());

        }
    }

    private void playerTurn(Player player, Enemy enemy) {
        boolean validTurn = false;

        while (!validTurn) {
            System.out.println("\nChoose your action: (Number)");
            System.out.println("0. Help");
            System.out.println("1. Attack");

            if (player.canUseOverdrive()) {
                System.out.println("2. Activate Overdrive");
            }

            if (player.canUseReapersCalling()) {
                System.out.println("3. Activate Reaper's Calling");
            }

            if (player.isReapersCallingActive()) {
                System.out.println("4. Black Mamba");
            }

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 0:
                    System.out.println("\n===== HELP MENU =====");
                    System.out.println("1 = Normal Attack");
                    System.out.println("2 = Activate Overdrive");
                    System.out.println("3 = Activate Reaper's Calling");
                    System.out.println("4 = Black Mamba");
                    System.out.println("\nOverdrive and Reaper's calling are transformation that boosts attack power.");
                    System.out.println("Reaper's Calling unlocks at low HP.");
                    System.out
                            .println("Black Mamba is the ultimate attack that is only usable during Reaper's Calling.");
                    System.out.println("=====================");
                    break;

                case 1:
                    int damage = player.getEffectiveAttack();
                    System.out.println(player.getName() + " attacks for " + damage);
                    enemy.takeDamage(damage);
                    validTurn = true;
                    break;

                case 2:
                    if (player.canUseOverdrive()) {
                        player.activateOverdrive();

                        int overdriveDamage = player.getEffectiveAttack();
                        System.out.println(player.getName() + " attacks in Overdrive for " + overdriveDamage);
                        enemy.takeDamage(overdriveDamage);
                        validTurn = true;
                    } else {
                        System.out.println("Overdrive is not available. Choose another action.");
                    }
                    break;

                case 3:
                    if (player.canUseReapersCalling()) {
                        player.activateReapersCalling();

                        int reaperscallingDamage = player.getEffectiveAttack();
                        System.out
                                .println(player.getName() + " attacks in Reaper's Calling for " + reaperscallingDamage);
                        enemy.takeDamage(reaperscallingDamage);
                        validTurn = true;
                    } else {
                        System.out.println("Reaper's Calling is not available. Choose another action.");
                    }
                    break;

                case 4:
                    if (player.isReapersCallingActive()) {
                        int blackMambaDamage = player.useBlackMamba();
                        enemy.takeDamage(blackMambaDamage);
                        validTurn = true;
                    } else {
                        System.out.println("Black Mamba is not available. Choose another action.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Choose another action.");
                    break;
            }
        }
    }
}