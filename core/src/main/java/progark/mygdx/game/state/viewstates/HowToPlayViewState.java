package progark.mygdx.game.state.viewstates;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.controller.HowToPlayController;
import progark.mygdx.game.manager.ViewStateManager;


public class HowToPlayViewState extends BaseViewState {
    private HowToPlayController howToPlayControllerController;
    private FirebaseInterface _FBIC;

    public HowToPlayViewState(ViewStateManager viewStateManager, FirebaseInterface _FBIC) {
        super(viewStateManager);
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

    public ViewStateManager getStateManager() {
        return viewStateManager;
    }

}

