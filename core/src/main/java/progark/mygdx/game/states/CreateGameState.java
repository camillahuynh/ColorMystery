package progark.mygdx.game.states;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.CreateGameController;
import progark.mygdx.game.main;
import progark.mygdx.game.view.CreateGameView;

public class CreateGameState extends BaseState {
    private CreateGameController controller;
    private CreateGameView createGameView;
    private FirebaseInterface _FBIC;

    public CreateGameState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this._FBIC = _FBIC;
        this.controller = new CreateGameController(this, _FBIC);
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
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
        createGameView.render(sb); // uses same view that controller uses
    }

    @Override
    public void exit() {

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        createGameView.resize(width, height); // keep stage correctly scaled
    }

    @Override
    public void dispose() {
        controller.dispose(); // cleans up view too
    }
}
