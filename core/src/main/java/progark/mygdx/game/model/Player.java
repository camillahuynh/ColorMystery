package progark.mygdx.game.model;

import java.util.Objects;

public class Player {
    private Settings settings;
    private String name;
    private int score;
    private boolean isFinished;
    private boolean isColorblind;

    public Player() {
        this.name = "";
        this.score = 0;
        this.isFinished = false;
        this.isColorblind = false;
    }

    public Player(String name, int score, boolean isFinished, boolean isColorblind ) {
        this.name = name;
        this.score = score;
        this.isFinished = isFinished;
        this.isColorblind = isColorblind;
    }

    /**
     * @return the name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     * updates the player's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the score of the player (in a game)
     */
    public int getScore() {
        return score;
    }

    /**
     * @param score
     * updates the score of the player
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * @return whether the player has finished the game
     */
    public boolean getIsFinished() {
        return isFinished;
    }

    /**
     * @param isFinished
     * updates whether the player has finished the game
     */
    public void setFinished(boolean isFinished) {
        this.isFinished = isFinished;
    }

    /**
     * @return whether the player wants to play colorblind mode
     */
    public boolean getIsColorblind(){ return isColorblind; }

    /**
     * @param isColorblind
     * updates colorblind mode for this player
     */
    public void setIsColorblind(boolean isColorblind){ this.isColorblind = isColorblind; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return score == player.score &&
            isFinished == player.isFinished &&
            isColorblind == player.isColorblind &&
            Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score, isFinished, isColorblind);
    }

    @Override
    public String toString() {
        return "Player{" +
            "name='" + name + '\'' +
            ", score=" + score +
            ", isFinished=" + isFinished +
            ", isColorblind=" + isColorblind +
            '}';
    }
}
