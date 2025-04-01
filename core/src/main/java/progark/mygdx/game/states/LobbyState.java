package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.LobbyController;
import progark.mygdx.game.controller.StartMenuController;

public class LobbyState extends BaseState {
    private LobbyController lobbyController;
    private FirebaseInterface _FBIC;

    public LobbyState(StateManager stateManager, FirebaseInterface _FBIC, String nickname, String pin, String mode, String level, String player) {
        super(stateManager);
        this._FBIC = _FBIC;
        Gdx.app.log("DEBUG", "StartMenuState created!");
        this.lobbyController = new LobbyController(this, _FBIC, nickname, pin, mode, level, player);
    }

    @Override
    public void enter() {

    }

    @Override
    public void handleInput() {

    }

    @Override
    public void update(float dt) {
        lobbyController.update(dt);
        camera.update();

    }

    @Override
    public void render(SpriteBatch sb) {
        lobbyController.render(sb);
    }

    @Override
    public void exit() {

    }

    @Override
    public void dispose() {
        lobbyController.dispose();
    }

    public StateManager getStateManager() {
        return stateManager;
    }

}

