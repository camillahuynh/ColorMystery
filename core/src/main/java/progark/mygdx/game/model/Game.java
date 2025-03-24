package progark.mygdx.game.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import progark.mygdx.game.model.DecodingBoard;

public class Game {
    private final List<DecodingBoard> decodingBoards = new ArrayList<>();
    private Mode mode;

    public List<DecodingBoard> getDecodingBoards() {
        return Collections.unmodifiableList(decodingBoards);
    }

    public void addDecodingBoard(DecodingBoard decodingBoard) {
        this.decodingBoards.add(decodingBoard);
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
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
