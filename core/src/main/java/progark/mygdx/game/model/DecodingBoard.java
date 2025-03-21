package progark.mygdx.game.model;

import java.util.List;
import java.util.ArrayList;

import progark.mygdx.game.model.PegCombination.PegCombination;

public class DecodingBoard {
    private Game game;
    private int playerId;
    private List<PegCombination> keyPegs;
    private List<PegCombination> codePegs;
    private boolean isSolved;
    private int score;

    public DecodingBoard(Game game, int playerId) {
        this.game = game;
        this.playerId = playerId;
        this.keyPegs = new ArrayList<>();
        this.codePegs = new ArrayList<>();
        this.isSolved = false;
        this.score = 0;
    }

    /**
     * @return the game object of the decoding board
     */
    public Game getGame() {
        return game;
    }

    /**
     * @param game
     * sets the game which the decoding board is related to
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * @return the playerId of the player of this decoding board
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * @param playerId of the player
     * sets the playerId of the player of the decoding board
     */
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    /**
     * @return a list of all of the feedback (key pegs) related to the guesses (code pegs)
     */
    public List<PegCombination> getKeyPegs() {
        return keyPegs;
    }

    /**
     * @param keyPegCombination
     * add a combination of key pegs from guessEvaluator to the decoding board
     */
    public void addKeyPegCombination(PegCombination keyPegCombination) {
        keyPegs.add(keyPegCombination);
    }

    /**
     * @return all the guesses (code pegs) related to this game by this.player
     */
    public List<PegCombination> getCodePegs() {
        return codePegs;
    }

    /**
     * @param codePegCombination
     * add a guess (code pegs) related to this game by this.player
     */
    public void addCodePegCombination(PegCombination codePegCombination) {
        codePegs.add(codePegCombination);
    }

    /**
     * @return whether the decoding board is solved or not
     */
    public boolean isSolved() {
        return isSolved;
    }

    /**
     * @param solved
     * update whether the decoding board is solved or not
     */
    public void setSolved(boolean solved) {
        isSolved = solved;
    }

    /**
     * @return the score of the decoding
     */
    public int getScore() {
        return score;
    }

    /**
     * @param score
     * update the score of the decoding board
     */
    public void setScore(int score) {
        this.score = score;
    }
}
