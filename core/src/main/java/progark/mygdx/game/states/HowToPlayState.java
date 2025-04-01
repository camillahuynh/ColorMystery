package progark.mygdx.game.states;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.HowToPlayController;


public class HowToPlayState extends BaseState {
    private HowToPlayController howToPlayControllerController;
    private FirebaseInterface _FBIC;

    public HowToPlayState(StateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this._FBIC = _FBIC;
        this.howToPlayControllerController = new HowToPlayController(this, _FBIC);

    }

    @Override
    public void enter() {

    }

    @Override
    public void handleInput() {

    }

    @Override
    public void update(float dt) {
        howToPlayControllerController.update(dt);
        camera.update();

    }

    @Override
    public void render(SpriteBatch sb) {
        howToPlayControllerController.render(sb);
    }

    @Override
    public void exit() {

    }

    @Override
    public void dispose() {
        howToPlayControllerController.dispose();
    }

    public StateManager getStateManager() {
        return stateManager;
    }

}

