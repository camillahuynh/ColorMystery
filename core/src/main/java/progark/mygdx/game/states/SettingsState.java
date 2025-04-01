package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.SettingsController;
import progark.mygdx.game.main;

public class SettingsState extends BaseState {
    private SettingsController controller;
    private FirebaseInterface _FBIC;

    public SettingsState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this._FBIC = _FBIC;
        this.controller = new SettingsController(this, _FBIC);
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
    }
    @Override
    public void enter() {
        System.out.println("Entered SettingsState");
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
        controller.dispose();
    }

    public StateManager getStateManager() {
        return stateManager;
    }
}
