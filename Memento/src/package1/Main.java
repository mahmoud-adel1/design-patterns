package package1;

public class Main {
    public static void main(String[] args) {
        Game game = new Game("Mahmoud",0);
        CareTaker careTaker = new CareTaker();
        careTaker.save(game);
        game.setPlayerScore(50);
        careTaker.save(game);
        game.setPlayerScore(100);
        System.out.println(game.getPlayerScore());
        System.out.println("Undo");
        careTaker.revert(game);
        System.out.println(game.getPlayerScore());

    }
}
