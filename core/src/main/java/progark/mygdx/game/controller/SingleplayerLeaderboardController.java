package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.LeaderboardState;

public class SingleplayerLeaderboardController extends AbstractLeaderboardController {

    public SingleplayerLeaderboardController(LeaderboardState leaderboardState, FirebaseInterface _FBIC, Player player) {
        super(leaderboardState, _FBIC, player);
    }

    @Override
    public void loadScores() {
        /*_FBIC.getSingleplayerScores(playerScores -> {
            Gdx.app.postRunnable(() -> {
                if (leaderBoardView != null) {
                    leaderBoardView.setMap(playerScores);
                    System.out.println("Singleplayer Scores: " + playerScores);
                }
            });
        }, () -> {
            Gdx.app.postRunnable(() -> {
                System.err.println("Failed to load singleplayer scores.");
            });
        });*/
    }
}
