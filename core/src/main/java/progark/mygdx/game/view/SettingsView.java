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
    private Texture settingsTitleTexture;
    private Texture colorBlindTextTexture;
    private Texture musicTextTexture;
    private OrthographicCamera camera;

    public SettingsView() {
        // Load background image
        backgroundTexture = new Texture("gui/Backgrounds/PlainBackground.png");
        crossButtonTexture = new Texture("gui/Buttons/CrossButton.png");
        settingsTitleTexture = new Texture("gui/Titles/SettingsTitle.png");
        colorBlindTextTexture = new Texture("gui/Texts/ColorBlindText.png");
        musicTextTexture = new Texture("gui/Texts/MusicText.png");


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
        batch.draw(crossButtonTexture, main.WIDTH - 50, main.HEIGHT - 40, 25, 22);
        batch.draw(settingsTitleTexture, 10, main.HEIGHT-140, main.WIDTH-10, (main.HEIGHT) /8);
        batch.draw(colorBlindTextTexture, 20, main.HEIGHT-200, main.WIDTH/2, main.HEIGHT/24);
        batch.draw(musicTextTexture,20, main.HEIGHT-300, main.WIDTH/6, main.HEIGHT/24);
        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
    }
}
