public class Main {
    public static void main(String[] args) {
        
        EnemyFactory birdFactory = new BirdFactory();
        EnemyFactory turtleFactory = new TurtleFactory();
        Enemy bird = birdFactory.createEnemy();
        Enemy turtle = turtleFactory.createEnemy();
        bird.showUp();
        turtle.showUp();
    }
}