public class EnemyFactory {
    
    public Enemy createEnemy(int floorNumber) {
        if (floorNumber == 1) {
            return new Enemy("Goblin", 50, 10, 2, 20);
        } else if (floorNumber == 2) {
            return new Enemy("Skeleton", 75, 15, 4, 35);
        } else if (floorNumber == 3) {
            return new Enemy("Shadow Beast", 100, 22, 6, 50);
        } else {
            return new Enemy("Abyss Warrior", 130, 28, 8, 70);
        }
    }    

    public Enemy createBoss(int floorNumber) {
        if (floorNumber == 1) {
            return new BossEnemy("Goblin King", 120, 18, 5, 80);
        } else if (floorNumber == 2) {
            return new BossEnemy("Demon dog", 170, 25, 7, 120);
        } else if (floorNumber == 3) {
            return new BossEnemy("Guardian of the Deep", 170, 25, 7, 120);
        } else {
            return new BossEnemy("Dungeon Monarch", 300, 45, 14, 250);
        }
    }
}
