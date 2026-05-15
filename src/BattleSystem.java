public class BattleSystem {
    public void startBattle (Player player, Enemy enemy) {
        System.out.println("\n Battle Started: " + player.getName() + " vs " + enemy.getName());

        while (player.alive() && enemy.alive()) {
            int playerDamage = player.getEffectiveAttack();
            System.out.println(player.getName() + " attacks for " + playerDamage);
            enemy.takeDamage(playerDamage);

            if (!enemy.alive()) {
                System.out.println(enemy.getName() + " defeated!");
                player.xpGain(enemy.getXpReward());
                break;
            }

            int enemyDamage = enemy.getBaseAttack();
            System.out.println(enemy.getName() + " attacks for " + enemyDamage);
            player.takeDamage(enemyDamage);

            System.out.println(player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());
            System.out.println(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());
        }
    }
}
