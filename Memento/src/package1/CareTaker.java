package package1;

import java.util.Stack;

public class CareTaker {
    private Stack<CheckPoint> checkPoints;

    public CareTaker() {
        checkPoints = new Stack<>();
    }

    public void save(Game game) {
        checkPoints.push(game.createCheckPoint());
    }

    public void revert(Game game) {
        if (!checkPoints.empty()) {
            game.revert(checkPoints.pop());
        }
    }

}
