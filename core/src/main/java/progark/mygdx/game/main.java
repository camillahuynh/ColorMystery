package progark.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.view.CreateGameView;
import progark.mygdx.game.view.SettingsView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends ApplicationAdapter {
    public static final int WIDTH = 480;
    public static final int HEIGHT = 800;

    private SpriteBatch batch;
    private CreateGameView createGameView; // Create an instance of SettingsView
    private FirebaseInterface _FBIC;

    public main(FirebaseInterface FBIC) {
        _FBIC = FBIC;
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        createGameView = new CreateGameView(); // Initialize SettingsView
        _FBIC.SomeFunction();
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Render the settings view (shows HomePage.png)
        createGameView.render(batch);
    }

    @Override
    public void dispose() {
        batch.dispose();
        createGameView.dispose();
    }
}

