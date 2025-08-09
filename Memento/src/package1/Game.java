package package1;

public class Game {
    private String playerName;
    private int playerScore;

    public Game(String playerName, int playerScore) {
        this.playerName = playerName;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }

    public CheckPoint createCheckPoint() {
        return new CheckPoint(playerName, playerScore);
    }

    public void revert(CheckPoint checkPoint) {
        this.playerName = checkPoint.getPlayerName();
        this.playerScore = checkPoint.getPlayerScore();
    }
}
