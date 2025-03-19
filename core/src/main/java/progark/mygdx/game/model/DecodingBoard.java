package progark.mygdx.game.model;
import progark.mygdx.game.model.PegCombination.Peg.PegInterface;
import progark.mygdx.game.model.PegCombination.PegCombination;
import java.util.List;
import java.util.ArrayList;

public class DecodingBoard {
    private Game game;
    private int playerId;
    private List<PegCombination> keyPegs;
    private List<PegCombination> codePegs;
    private boolean isSolved;
    private int score;

    public DecodingBoard(Game game) {
        this.game = game;
        this.keyPegs = new ArrayList<>();
        this.codePegs = new ArrayList<>();
        this.isSolved = false;
        this.score = 0;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public List<PegCombination> getKeyPegs() {
        return keyPegs;
    }

    public void setKeyPegs(List<PegCombination> keyPegs) {
        this.keyPegs = keyPegs;
    }

    public List<PegCombination> getCodePegs() {
        return codePegs;
    }

    public void setCodePegs(List<PegCombination> codePegs) {
        this.codePegs = codePegs;
    }

    public boolean isSolved() {
        return isSolved;
    }

    public void setSolved(boolean solved) {
        isSolved = solved;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
