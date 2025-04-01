package progark.mygdx.game.states;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.SettingsController;

public class SettingsState extends BaseState {
    private SettingsController controller;
    private FirebaseInterface _FBIC;

    public SettingsState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this.controller = new SettingsController(this, _FBIC);
        this._FBIC = _FBIC;
    }
    @Override
    public void enter() {

    }

    @Override
    public void handleInput() {

    }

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
    public void exit() {

    }

    @Override
    public void dispose() {

    }

    public StateManager getStateManager() {
        return stateManager;
    }
}
