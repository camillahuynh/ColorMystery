package progark.mygdx.game.model;
public class Player {
    private Settings settings;
    private String name;
    private int score;
    private boolean isFinished;

    // Empty constructor
    public Player() {
        this.name = "";
        this.score = 0;
        this.isFinished = false;
    }

    // Constructor with arguments
    public Player(String name, int score, boolean isFinished) {
        this.name = name;
        this.score = score;
        this.isFinished = isFinished;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean getIsFinished() {
        return isFinished;
    }

    public void setFinished(boolean isFinished) {
        this.isFinished = isFinished;
    }
}
