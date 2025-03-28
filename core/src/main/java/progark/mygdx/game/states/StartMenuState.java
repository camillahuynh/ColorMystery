package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.StartMenuController;

public class StartMenuState extends BaseState {
    private StartMenuController controller;
    private FirebaseInterface _FBIC;

    public StartMenuState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this._FBIC = _FBIC;
        Gdx.app.log("DEBUG", "StartMenuState created!");
        this.controller = new StartMenuController(this, _FBIC);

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
        controller.dispose();
    }

    public StateManager getStateManager() {
        return stateManager;
    }

}
