public interface EnemyFactory {
    Enemy createEnemy();
    Enemy createEnemy(String name, int damage, int health);
}
