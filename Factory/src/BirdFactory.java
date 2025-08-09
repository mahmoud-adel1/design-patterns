public class BirdFactory implements EnemyFactory{

    @Override
    public Enemy createEnemy() {
        return new Bird();
    }

    @Override
    public Enemy createEnemy(String name, int damage, int health) {
        return new Bird(name, damage, health);
    }
}
