package progark.mygdx.game.model;
import progark.mygdx.game.model.Mode.Mode;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private int id;
    private List<DecodingBoard> decodingBoards;

    private Mode mode;

    public Game() {
        this.decodingBoards = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<DecodingBoard> getDecodingBoards() {
        return decodingBoards;
    }

    public void setDecodingBoards(List<DecodingBoard> decodingBoards) {
        this.decodingBoards = decodingBoards;
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

}
