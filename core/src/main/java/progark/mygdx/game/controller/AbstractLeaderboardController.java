package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.state.viewstates.LeaderboardViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.LeaderBoardView;

public abstract class AbstractLeaderboardController {
    protected LeaderBoardView leaderBoardView;
    protected LeaderboardViewState state;
    protected GameContext context;

    public AbstractLeaderboardController(LeaderboardViewState leaderboardState, GameContext context) {
        this.state = leaderboardState;
        this.context = context;
        this.leaderBoardView = new LeaderBoardView(state.getCamera());
        Gdx.input.setInputProcessor(leaderBoardView.getStage());
    }

    public abstract void loadScores();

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
