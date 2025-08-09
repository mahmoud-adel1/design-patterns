public class TurtleFactory implements EnemyFactory{

    @Override
    public Enemy createEnemy() {
        return new Turtle();
    }

    @Override
    public Enemy createEnemy(String name, int damage, int health) {
        return new Turtle(name, damage, health);
    }
}
