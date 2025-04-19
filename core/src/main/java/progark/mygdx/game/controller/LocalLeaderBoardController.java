package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.LeaderboardState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.LocalLeaderBoardView;

public class LocalLeaderBoardController {
    private LocalLeaderBoardView localLeaderBoardView;
    private LeaderboardState state;
    private FirebaseInterface _FBIC;
    private int lenLeaderboard;
    private String pin;
    private String nickname;

    public LocalLeaderBoardController(LeaderboardState leaderboardState, FirebaseInterface _FBIC, String pin, String nickname) {
        this.state = leaderboardState;
        this._FBIC = _FBIC;
        this.localLeaderBoardView = new LocalLeaderBoardView(state.getCamera());
        this.lenLeaderboard = 10;
        this.pin = pin;
        this.nickname = nickname;
        Gdx.input.setInputProcessor(localLeaderBoardView.getStage());
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPosition);

            if (localLeaderBoardView.getExitButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                localLeaderBoardView.setExitButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
                        localLeaderBoardView.setExitButtonPressed(false);
                    }
                }, 0.1f);
                System.out.println("Exited to home page");
            }
        }
    }
    /*
    public void getPlayerAndScore() {
        _FBIC.getPlayerAndScore(pin, playerScores -> {
            Gdx.app.postRunnable(() -> {
                if (localLeaderBoardView != null) {
                    localLeaderBoardView.setMap(playerScores);
                    System.out.println(playerScores);
                }
            });
        });
    }*/

    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        localLeaderBoardView.render(sb);
    }

    public void enter() {
    }

    public void dispose() {
        localLeaderBoardView.dispose();
    }

    public void exit() {
        dispose();
    }
}
