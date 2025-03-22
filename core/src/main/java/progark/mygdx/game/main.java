package progark.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

import progark.mygdx.game.view.JoinGameView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    public static final int WIDTH = 480;
    public static final int HEIGHT = 800;
    private JoinGameView joinGameView;
    private OrthographicCamera camera;
    private SpriteBatch batch;
    private Texture image;
    FirebaseInterface _FBIC;
    public main(FirebaseInterface FBIC) {
        _FBIC = FBIC;
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        joinGameView = new JoinGameView();
        _FBIC.SomeFunction();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        //batch.begin();
        //batch.draw(image, 140, 210);
        //batch.end();
        //joinView.render(batch);
        joinGameView.render(batch);
    }

    @Override
    public void dispose() {
        batch.dispose();
        //image.dispose();
        joinGameView.dispose();
        //joinView.dispose();
    }
}
