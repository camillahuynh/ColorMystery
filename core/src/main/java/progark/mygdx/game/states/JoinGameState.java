package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.CreateGameController;
import progark.mygdx.game.controller.JoinGameController;
import progark.mygdx.game.main;
import progark.mygdx.game.view.CreateGameView;

public class JoinGameState extends BaseState {
    private JoinGameController controller;
    //private CreateGameView createGameView;
    private FirebaseInterface _FBIC;

    public JoinGameState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this._FBIC = _FBIC;
        this.controller = new JoinGameController(this, _FBIC);
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
    }

    @Override
    public void enter() {
        System.out.println("Entered CreateGameState!");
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
        controller.update(Gdx.graphics.getDeltaTime());
        controller.render(sb); // uses same view that controller uses
    }

    @Override
    public void exit() {

    }

    @Override
    public void dispose() {
        controller.dispose(); // cleans up view too
    }

    public StateManager getStateManager() {
        return stateManager;
    }
}
