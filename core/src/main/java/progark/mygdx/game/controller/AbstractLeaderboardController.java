package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.state.viewstates.BaseViewState;
import progark.mygdx.game.state.viewstates.MultiplayerLeaderboardViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.LeaderBoardView;

public abstract class AbstractLeaderboardController {
    protected LeaderBoardView leaderBoardView;
    protected BaseViewState state;
    protected GameContext context;

    public AbstractLeaderboardController(BaseViewState leaderboardState, GameContext context) {
        this.state = leaderboardState;
        this.context = context;
        this.leaderBoardView = new LeaderBoardView(state.getCamera());
        Gdx.input.setInputProcessor(leaderBoardView.getStage());
    }

    public abstract void loadScores();

    public abstract void handleInput();

    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        leaderBoardView.render(sb);
    }

    public void enter() {
    }

    public void dispose() {
        leaderBoardView.dispose();
    }

    public void exit() {
        dispose();
    }
}
