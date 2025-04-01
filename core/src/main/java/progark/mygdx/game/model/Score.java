package progark.mygdx.game.model;

public class Score {
    private Game game;
    private int scoreNum;

    public Score(){
        this.scoreNum = 0;
    }

    public int getScoreNum() {
        return scoreNum;
    }
    public void setScoreNum(int scoreNum) {
        this.scoreNum = scoreNum;
    }
    public void incrementScoreNum() {
        this.scoreNum ++;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((game == null) ? 0 : game.hashCode());
        result = prime * result + scoreNum;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Score other = (Score) obj;
        if (scoreNum != other.scoreNum)
            return false;
        return true;
    }
    @Override
    public String toString() {
        return "Score [scoreNum=" + scoreNum + "]";
    }

}
