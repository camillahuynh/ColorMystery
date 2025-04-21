package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.LeaderboardState;

public class MultiplayerLeaderboardController extends AbstractLeaderboardController {
    private String pin;

    public MultiplayerLeaderboardController(LeaderboardState leaderboardState, FirebaseInterface _FBIC, String pin, Player player) {
        super(leaderboardState, _FBIC, player);
        this.pin = pin;
    }

    public void loadScores() {
        _FBIC.getPlayerAndScore(pin, playerScores -> {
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
