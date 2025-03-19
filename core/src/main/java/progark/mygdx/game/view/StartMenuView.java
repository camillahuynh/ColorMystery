package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import progark.mygdx.game.main;

public class StartMenuView {

    private Texture backgroundTexture;
    private Texture buttonTexture;
    private Texture newGameButtonTexture;
    private Texture tutorialButtonTexture;
    private Texture settingsButtonTexture;
    private OrthographicCamera camera;

    public StartMenuView() {
        // Load background and button images
        backgroundTexture = new Texture("gui/Backgrounds/HomePage.png");
        buttonTexture = new Texture("gui/Buttons/JoinGameButton.png");
        newGameButtonTexture = new Texture("gui/Buttons/NewGameButton.png");
        tutorialButtonTexture = new Texture("gui/Buttons/TutorialButton.png");
        settingsButtonTexture = new Texture("gui/Buttons/SettingsButton.png");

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

        // Set button width to half the width of the screen
        float buttonWidth = main.WIDTH / 2;
        // Keep the same aspect ratio for the button (based on original texture size)
        float buttonHeight = buttonTexture.getHeight() * (buttonWidth / buttonTexture.getWidth());

        // Calculate the position to center the first button
        float buttonX = (main.WIDTH - buttonWidth) / 2;
        float buttonY = (main.HEIGHT - buttonHeight * 3) / 2 + 100;

        // Draw the buttons
        batch.draw(buttonTexture, buttonX, buttonY, buttonWidth, buttonHeight);

        float newGameButtonY = buttonY - buttonHeight - 20; // 20 pixels space between buttons
        batch.draw(newGameButtonTexture, buttonX, newGameButtonY, buttonWidth, buttonHeight);

        float tutorialButtonY = newGameButtonY - buttonHeight - 20; // 20 pixels space between buttons
        batch.draw(tutorialButtonTexture, buttonX, tutorialButtonY, buttonWidth, buttonHeight);

        float settingsButtonWidth = settingsButtonTexture.getWidth() / 10;
        float settingsButtonHeight = settingsButtonTexture.getHeight() / 12;
        float settingsButtonX = main.WIDTH - settingsButtonWidth - 15; // 10 pixels from the right edge
        float settingsButtonY = main.HEIGHT - settingsButtonHeight - 15; // 10 pixels from the top edge
        batch.draw(settingsButtonTexture, settingsButtonX, settingsButtonY, settingsButtonWidth, settingsButtonHeight);

        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
        buttonTexture.dispose();
        newGameButtonTexture.dispose();
        tutorialButtonTexture.dispose();
        settingsButtonTexture.dispose();
    }
}
