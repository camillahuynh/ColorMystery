package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import progark.mygdx.game.main;

public class SettingsView {

    private Texture backgroundTexture;
    private Texture crossButtonTexture;
    private OrthographicCamera camera;

    public SettingsView() {
        // Load background image
        backgroundTexture = new Texture("gui/Backgrounds/PlainBackground.png"); // Make sure this is in "assets/"
        crossButtonTexture = new Texture("gui/Buttons/CrossButton.png");

        // Set up camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);
        batch.draw(crossButtonTexture, main.WIDTH - 40, main.HEIGHT - 40, 25, 25);
        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
    }
}
