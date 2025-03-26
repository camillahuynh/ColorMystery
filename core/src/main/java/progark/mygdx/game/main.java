package progark.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.view.CreateGameView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    public static float WIDTH;
    public static float HEIGHT;
    private SpriteBatch batch;
    //private Texture image;
    private FirebaseInterface _FBIC;
    private CreateGameView createGameView;

    public main(FirebaseInterface FBIC) {
        _FBIC = FBIC;
    }

    @Override
    public void create() {
        WIDTH = Gdx.graphics.getWidth();
        HEIGHT = Gdx.graphics.getHeight();
        batch = new SpriteBatch();
        //image = new Texture("libgdx.png");
        _FBIC.SomeFunction();
        createGameView = new CreateGameView(new OrthographicCamera());
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        //batch.begin();
        //batch.draw(image, 140, 210);
        //batch.end();
        createGameView.render(batch);
    }

    @Override
    public void dispose() {
        batch.dispose();
        //image.dispose();
        createGameView.dispose();
    }
}
