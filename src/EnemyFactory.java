public class EnemyFactory {

    public Enemy createEnemy(int floorNumber, int fightNumber) {
        if (floorNumber == 1) {
            if (fightNumber == 1) {
                return new Enemy("Goblin Scout", 50, 10, 2, 20);
            } else if (fightNumber == 2) {
                return new Enemy("Goblin Brute", 60, 12, 3, 25);
            } else {
                return new Enemy("Cave Wolf", 70, 14, 3, 30);
            }
        } else if (floorNumber == 2) {
            if (fightNumber == 1) {
                return new Enemy("Skeleton Grunt", 80, 17, 4, 40);
            } else if (fightNumber == 2) {
                return new Enemy("Bone Archer", 90, 20, 4, 45);
            } else {
                return new Enemy("Wraith Soldier", 105, 22, 5, 55);
            }
        } else if (floorNumber == 3) {
            if (fightNumber == 1) {
                return new Enemy("Shadow Beast", 120, 26, 6, 65);
            } else if (fightNumber == 2) {
                return new Enemy("Venom Stalker", 135, 29, 6, 75);
            } else {
                return new Enemy("Abyss Knight", 155, 32, 8, 90);
            }
        } else {
            if (fightNumber == 1) {
                return new Enemy("Abyss Legend", 170, 36, 9, 100);
            } else if (fightNumber == 2) {
                return new Enemy("Reaper Hound", 190, 40, 10, 115);
            } else {
                return new Enemy("Void Executioner", 215, 44, 12, 135);
            }
        }
    }

    public Enemy createBoss(int floorNumber) {
        if (floorNumber == 1) {
            return new BossEnemy("Goblin King", 120, 18, 5, 80);
        } else if (floorNumber == 2) {
            return new BossEnemy("Demon Dog", 170, 27, 7, 120);
        } else if (floorNumber == 3) {
            return new BossEnemy("Guardian of the Deep", 230, 38, 10, 170);
        } else {
            return new BossEnemy("Dungeon Monarch", 320, 52, 15, 300);
        }
    }

    public Enemy createGauntletBoss(int bossNumber) {
        if (bossNumber == 1) {
            return new BossEnemy("The One Who Holds the Final Key", 650, 70, 25, 300, 2, 0);
        } else if (bossNumber == 2) {
            return new BossEnemy("The World Devourer", 850, 75, 35, 350, 1, 25);
        } else if (bossNumber == 3) {
            return new BossEnemy("The Thousand-Eyed Horror", 700, 110, 15, 400, 1, 0);
        } else if (bossNumber == 4) {
            return new BossEnemy("The Bell of Extinction", 850, 52, 30, 450, 3, 0);
        } else {
            return new BossEnemy("The Last Enemy of Mankind", 1400, 70, 45, 700, 3, 20);
        }
    }
}