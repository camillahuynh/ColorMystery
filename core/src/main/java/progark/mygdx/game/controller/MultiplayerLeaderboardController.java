package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.state.viewstates.LeaderboardViewState;

public class MultiplayerLeaderboardController extends AbstractLeaderboardController {
    private String pin;

    public MultiplayerLeaderboardController(LeaderboardViewState leaderboardState, GameContext context) {
        super(leaderboardState, context);
        this.pin = pin;
    }

    public void loadScores() {
        context.getFirebaseInterface().getPlayerAndScore(pin, playerScores -> {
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
}
