package progark.mygdx.game.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import progark.mygdx.game.model.PegCombination.PegCombination;

public class CodeEvaluator {
    private final Game game;

    public CodeEvaluator(Game game){
        this.game = Objects.requireNonNull(game, "Game cannot be null");
    }

    private List<DecodingBoard> getDecodingBoards(){
        return new ArrayList<>(this.game.getDecodingBoards());
    }

    public PegCombination evaluateCode(DecodingBoard decodingBoard){
        if(!game.getDecodingBoards().contains(decodingBoard)){
            throw new IllegalArgumentException("Decodingboard " + decodingBoard + " is not a part of this game.");
        }
        //PegCombination secretkey = game.getSecretKey();
    }
}
