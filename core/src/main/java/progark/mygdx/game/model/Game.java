package progark.mygdx.game.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import progark.mygdx.game.model.Mode.Mode;
import progark.mygdx.game.model.PegCombination.PegCombination;

public class Game {
    private List<DecodingBoard> decodingBoards;
    private final Mode mode;
    private final PegCombination secretCode;
    private final CodeGenerator codeGenerator;
    private final CodeEvaluator codeEvaluator;

    public Game(Mode mode){
        this.decodingBoards = new ArrayList<>();
        this.mode = mode;
        this.codeGenerator = new CodeGenerator(this);
        this.secretCode = codeGenerator.generateCode();
        this.codeEvaluator = new CodeEvaluator(this);
    }

    /**
     * @return all the decoding boards related to this game in an unmodifiable list (read-only)
     */
    public List<DecodingBoard> getDecodingBoards() {
        return Collections.unmodifiableList(decodingBoards);
    }

    /**
     * @param decodingBoard
     * adds decoding board to the game
     */
    public void addDecodingBoard(DecodingBoard decodingBoard) {
        this.decodingBoards.add(decodingBoard);
    }

    /**
     * @return the mode of the game
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * @return the secret code of the game
     */
    public PegCombination getSecretCode() {
        return secretCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Game game = (Game) o;
        return Objects.equals(decodingBoards, game.decodingBoards) && Objects.equals(mode, game.mode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(decodingBoards, mode);
    }

    @Override
    public String toString() {
        return "Game{" +
            "decodingBoards=" + decodingBoards +
            ", mode=" + mode +
            '}';
    }
}
