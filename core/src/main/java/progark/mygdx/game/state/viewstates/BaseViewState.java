package progark.mygdx.game.state.viewstates;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import progark.mygdx.game.main;
import progark.mygdx.game.manager.ViewStateManager;

public abstract class BaseViewState implements GameViewState {
    ViewStateManager viewStateManager;
    OrthographicCamera camera;
    Viewport viewport;

    public BaseViewState(ViewStateManager viewStateManager) {
        this.viewStateManager = viewStateManager;
        camera = new OrthographicCamera();
        viewport = new FitViewport(main.WIDTH, main.HEIGHT, camera);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        camera.update();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        camera.update();
    }

    public OrthographicCamera getCamera() {
        return camera;
    }
}
