package progark.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.manager.MusicManager;
import progark.mygdx.game.states.LeaderboardState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.states.StateManager;

import progark.mygdx.game.controller.LocalLeaderBoardController;
import progark.mygdx.game.view.LocalLeaderBoardView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    public static float WIDTH;
    public static float HEIGHT;
    private SpriteBatch batch;
    private StateManager stateManager;
    private FirebaseInterface _FBIC;

    public main(FirebaseInterface FBIC) {
        _FBIC = FBIC;
    }

    @Override
    public void create() {
        WIDTH = Gdx.graphics.getWidth();
        HEIGHT = Gdx.graphics.getHeight();

        batch = new SpriteBatch();
        MusicManager.getInstance().playMusic();
        _FBIC.SomeFunction();
        stateManager = new StateManager();

        // Set the initial state
        stateManager.setState(new StartMenuState(stateManager, _FBIC));
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        float dt = Gdx.graphics.getDeltaTime();
        stateManager.update(dt);
        stateManager.render(batch);
    }

    @Override
    public void dispose() {
        batch.dispose();
        stateManager.dispose();
    }
}
