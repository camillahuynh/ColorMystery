package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.GameController;
import progark.mygdx.game.model.Mode.Mode;
import progark.mygdx.game.model.Player;

public class GamePlayState extends BaseState {
    private final GameController controller;
    private final FirebaseInterface _FBIC;

    public GamePlayState(StateManager stateManager, Mode mode, Player player, FirebaseInterface FBIC) {
        super(stateManager);
        this._FBIC = FBIC;
        Gdx.app.log("DEBUG", "GamePlayState created!");
        this.controller = new GameController(this, mode, player);
    }

    @Override
    public void enter() {}

    @Override
    public void handleInput() {}

    @Override
    public void update(float dt) {
        controller.update(dt);
        camera.update();
    }

    @Override
    public void render(SpriteBatch sb) {
        controller.render(sb);
    }

    @Override
    public void exit() {}

    @Override
    public void dispose() {
        controller.dispose();
    }

    public StateManager getStateManager() {
        return stateManager;
    }

    public FirebaseInterface getFBIC() {
        return _FBIC;
    }
}

