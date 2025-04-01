package progark.mygdx.game.controller;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.model.DecodingBoard;
import progark.mygdx.game.model.Mode.Mode;
import progark.mygdx.game.view.GameView;
import progark.mygdx.game.states.GamePlayState;

public class GameController {
    private final GamePlayState gameState;
    private final Game game;
    private final Player player;
    private final DecodingBoard board;
    private final GameView gameView;

    public GameController(GamePlayState gameState, Mode mode, Player player) {
        this.gameState = gameState;
        this.game = new Game(mode);
        this.player = player;
        this.board = new DecodingBoard(game, player);
        this.game.addDecodingBoard(board);
        this.gameView = new GameView(mode.getNumPegs());
    }

    public void update(float dt) {
        gameView.getStage().act(dt);
        // TODO: handle input, game progression, win/loss check, etc.
    }

    public void render(SpriteBatch batch) {
        gameView.render(batch);
        gameView.getStage().draw();
    }

    public void resize(int width, int height) {
        gameView.resize(width, height);
    }

    public void dispose() {
        gameView.dispose();
    }
}
