package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import progark.mygdx.game.main;
import progark.mygdx.game.manager.MusicManager;

public class SettingsView {
    private OrthographicCamera camera;

    private Texture backgroundTexture;
    private Texture crossButtonTexture;
    private Texture settingsTitleTexture;
    private Texture colorBlindTextTexture;
    private Texture musicTextTexture;
    private Texture toggleBtnOffTexture;
    private Texture toggleBtnOnTexture;

    private Rectangle crossButtonBounds;
    private Rectangle toggleMusicBounds;
    private Rectangle toggleColorBlindBounds;
    private Stage stage;

    private boolean isMusicOn = true;
    private boolean isColorBlindModeEnabled = false;

    public SettingsView(OrthographicCamera camera) {
        //camera = new OrthographicCamera();
        this.camera = camera;
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
        stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));
        stage.getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        Gdx.input.setInputProcessor(stage);

        backgroundTexture = new Texture("gui/Backgrounds/PlainBackground.png");
        crossButtonTexture = new Texture("gui/Buttons/CrossButton.png");
        settingsTitleTexture = new Texture("gui/Titles/SettingsTitle.png");
        colorBlindTextTexture = new Texture("gui/Texts/ColorBlindText.png");
        musicTextTexture = new Texture("gui/Texts/MusicText.png");
        toggleBtnOffTexture = new Texture("gui/Buttons/ToggleBtnOff.png");
        toggleBtnOnTexture = new Texture("gui/Buttons/ToggleBtnOn.png");

        crossButtonBounds = new Rectangle(main.WIDTH - 50, main.HEIGHT - 40, 25, 22);
        toggleColorBlindBounds = new Rectangle(main.WIDTH/2-30, 400, main.WIDTH / 6f, main.HEIGHT / 24f);
        toggleMusicBounds = new Rectangle(main.WIDTH/2-30, 200, main.WIDTH / 6f, main.HEIGHT / 24f);
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);
        batch.draw(crossButtonTexture, crossButtonBounds.x, crossButtonBounds.y, crossButtonBounds.width, crossButtonBounds.height);
        batch.draw(settingsTitleTexture, 10, main.HEIGHT - 200, main.WIDTH - 10, main.HEIGHT / 8);
        batch.draw(colorBlindTextTexture, 60, 450, 350, main.HEIGHT / 17);
        batch.draw(musicTextTexture, 180, 250, 130, main.HEIGHT / 18);

        Texture switchMusicTexture = MusicManager.getInstance().isMusicOn() ? toggleBtnOnTexture : toggleBtnOffTexture;
        batch.draw(switchMusicTexture, toggleMusicBounds.x, toggleMusicBounds.y, toggleMusicBounds.width, toggleMusicBounds.height);

        Texture switchColorBlindTexture = toggleBtnOffTexture; // BYTTE TIL RIKTIG METODE FOR Å SJEKKE OM DEN ER PÅ ELLER AV
        batch.draw(switchColorBlindTexture, toggleColorBlindBounds.x, toggleColorBlindBounds.y, toggleColorBlindBounds.width, toggleColorBlindBounds.height);

        batch.end();
    }

    public Rectangle getCrossButtonBounds() {
        return crossButtonBounds;
    }

    public Rectangle getToggleMusicBounds() {
        return toggleMusicBounds;
    }

    public Rectangle getToggleColorBlindBounds() {
        return toggleColorBlindBounds;
    }

    public void dispose() {
        backgroundTexture.dispose();
        crossButtonTexture.dispose();
        settingsTitleTexture.dispose();
        colorBlindTextTexture.dispose();
        musicTextTexture.dispose();
        toggleBtnOffTexture.dispose();
        toggleBtnOnTexture.dispose();
    }
    public Stage getStage(){
        return this.stage;
    }

    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }
}
