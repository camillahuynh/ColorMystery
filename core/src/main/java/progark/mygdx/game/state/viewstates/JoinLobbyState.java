package progark.mygdx.game.state.viewstates;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.JoinLobbyController;
import progark.mygdx.game.manager.ViewStateManager;
import progark.mygdx.game.model.Game;

public class JoinLobbyState extends BaseViewState {
    private FirebaseInterface _FBIC;
    private JoinLobbyController joinLobbyController;

    public JoinLobbyState(ViewStateManager viewStateManager, FirebaseInterface _FBIC, String pin) {
        super(viewStateManager);
        this._FBIC = _FBIC;
        this.joinLobbyController = new JoinLobbyController(this, _FBIC, pin);
    }

    @Override
    public void enter() {

    }

    @Override
    public void handleInput() {

    }

    @Override
    public void update(float dt) {
        joinLobbyController.update(dt);
        camera.update();

    }

    @Override
    public void render(SpriteBatch sb) {
        joinLobbyController.render(sb);

    }

    @Override
    public void exit() {

    }

    @Override
    public void dispose() {

    }

    public ViewStateManager getStateManager() {
        return viewStateManager;
    }
}
