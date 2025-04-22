package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.state.viewstates.MultiplayerLeaderboardViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;

public class MultiplayerLeaderboardController extends AbstractLeaderboardController {
    private MultiplayerLeaderboardViewState state;
    private String pin;

    public MultiplayerLeaderboardController(MultiplayerLeaderboardViewState leaderboardState, GameContext context) {
        super(leaderboardState, context);
        this.state = leaderboardState;
        this.pin = context.getGame().getPin();
    }

    public void loadScores() {
        context.getFirebaseInterface().getScoresByPin(pin, playerScores -> {
            Gdx.app.postRunnable(() -> {
                if (leaderBoardView != null) {
                    leaderBoardView.setMap(playerScores);
                    System.out.println("Scores:" + playerScores);
                }
            });
        }, () -> {
            Gdx.app.postRunnable(() -> {
                System.err.println("Failed to load scores for pin: " + pin);
            });
        });
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPosition);

            if (leaderBoardView.getExitButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                leaderBoardView.setExitButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        state.getStateManager().setState(new StartMenuViewState(context));
                        leaderBoardView.setExitButtonPressed(false);
                    }
                }, 0.1f);
                System.out.println("Exited to home page");
            }
        }
    }
}
