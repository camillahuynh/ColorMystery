package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;

import javax.swing.plaf.nimbus.State;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.LeaderboardState;
import progark.mygdx.game.view.LocalLeaderBoardView;

public class LocalLeaderBoardController {
    private OrthographicCamera camera;
    private LocalLeaderBoardView localLeaderBoardView;
    private LeaderboardState leaderboardState;
    private FirebaseInterface _FBIC;
    private State state;

    public LocalLeaderBoardController(LeaderboardState leaderboardState, FirebaseInterface _FBIC) {
        this.leaderboardState = leaderboardState;
        this._FBIC = _FBIC;
        //this.localLeaderBoardView = localLeaderBoardView;
        camera = new OrthographicCamera();

    }

    public void handleInput(float x, float y) {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPosition);

            if (localLeaderBoardView.getExitButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                //state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
                System.out.println("Exit to home page"); // placeholder for switch page logic from state
            }

        }
    }
}
