package progark.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import progark.mygdx.game.manager.MusicManager;
import progark.mygdx.game.view.StartMenuView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    public static float WIDTH;
    public static float HEIGHT;
    private SpriteBatch batch;
    private FirebaseInterface _FBIC;
    private StartMenuView startMenuView;

    public main(FirebaseInterface FBIC) {
        _FBIC = FBIC;
    }

    @Override
    public void create() {
        WIDTH = Gdx.graphics.getWidth();
        HEIGHT = Gdx.graphics.getHeight();
        batch = new SpriteBatch();
        MusicManager.getInstance().playMusic();
        startMenuView = new StartMenuView();
        _FBIC.SomeFunction();
        Gdx.input.setInputProcessor(startMenuView.getStage());
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        startMenuView.render(batch);
    }

    @Override
    public void resize(int width, int height) {
        startMenuView.resize(width, height);
    }

    @Override
    public void dispose() {
        batch.dispose();
        startMenuView.dispose();
    }
}
