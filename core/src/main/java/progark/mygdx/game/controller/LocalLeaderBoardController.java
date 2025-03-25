package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.view.LocalLeaderBoardView;

public class LocalLeaderBoardController {
    private OrthographicCamera camera;
    private LocalLeaderBoardView localLeaderBoardView;

    public LocalLeaderBoardController(LocalLeaderBoardView localLeaderBoardView) {
        this.localLeaderBoardView = localLeaderBoardView;
        camera = new OrthographicCamera();
    }

    public void handleInput(float x, float y) {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPosition);

            if (localLeaderBoardView.getExitButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                System.out.println("Exit to home page"); // placeholder for switch page logic from state
            }

        }
    }
}
