package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.state.viewstates.LeaderboardViewState;

public class SingleplayerLeaderboardController extends AbstractLeaderboardController {

    public SingleplayerLeaderboardController(LeaderboardViewState leaderboardState, GameContext context) {
        super(leaderboardState, context);
    }

    @Override
    public void loadScores() {
        /*context.getFirebaseInterface().getSingleplayerScores(playerScores -> {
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
