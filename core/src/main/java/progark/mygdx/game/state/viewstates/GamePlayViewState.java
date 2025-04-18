package progark.mygdx.game.state.viewstates;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.controller.GameController;
import progark.mygdx.game.manager.ViewStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class GamePlayViewState extends BaseViewState {
    private GameController gameController;

    public GamePlayViewState(ViewStateManager stateManager, FirebaseInterface fbInterface, Game game) {
        super(stateManager);
        this.gameController = new GameController(game, fbInterface);
    }

    @Override
    public void enter() {

    }

    @Override
    public void handleInput() {

    }

    @Override
    public void update(float deltaTime) {
        gameController.update(deltaTime); // indirectly updates model logic
    }

    @Override
    public void render(SpriteBatch sb) {

    }

    @Override
    public void exit() {

    }

    @Override
    public void dispose() {

    }
}
