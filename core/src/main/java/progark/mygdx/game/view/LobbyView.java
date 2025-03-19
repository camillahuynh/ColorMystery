package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;

import progark.mygdx.game.main;

public class LobbyView {

    private Texture backgroundTexture;
    private Texture lobbyTitleTexture;
    private Texture pinTextTexture;
    private Texture playersTextTexture;
    private Texture startGameButtonTexture;
    private Texture exitButtonTexture;
    private Texture settingsButtonTexture;
    private OrthographicCamera camera;

    public LobbyView() {
        // Load background and button images
        backgroundTexture = new Texture("gui/Backgrounds/Background2.png");
        lobbyTitleTexture = new Texture("gui/Titles/LobbyTitle.png");
        pinTextTexture = new Texture("gui/Titles/LobbyTitle.png"); // endre denne når pin er laget av camilla
        playersTextTexture = new Texture("gui/Titles/LobbyTitle.png"); // endre denne når players er laget av camilla
        startGameButtonTexture = new Texture("gui/Buttons/StartGameButton.png");
        exitButtonTexture = new Texture("gui/Buttons/ExitButton.png");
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

        // Calculate title dimensions to match the width of the background
        float titleWidth = main.WIDTH;
        float titleHeight = lobbyTitleTexture.getHeight() * (titleWidth / lobbyTitleTexture.getWidth());
        float titleX = 0;
        float titleY = main.HEIGHT - titleHeight - 50;
        batch.draw(lobbyTitleTexture, titleX, titleY, titleWidth, titleHeight);

        // Calculate the position for the Start and Exit buttons
        float buttonWidth = main.WIDTH / 2;
        float buttonHeight = startGameButtonTexture.getHeight() * (buttonWidth / startGameButtonTexture.getWidth());
        float buttonX = (main.WIDTH - buttonWidth) / 2;

        // Position the Start button near the bottom
        float startButtonY = 100;
        batch.draw(startGameButtonTexture, buttonX, startButtonY, buttonWidth, buttonHeight);

        // Position the Exit button below the Start button with some space
        float exitButtonY = startButtonY - buttonHeight - 20;
        batch.draw(exitButtonTexture, buttonX, exitButtonY, buttonWidth, buttonHeight);

        // Settings button remains in the same position as before
        float settingsButtonWidth = settingsButtonTexture.getWidth() / 10;
        float settingsButtonHeight = settingsButtonTexture.getHeight() / 12;
        float settingsButtonX = main.WIDTH - settingsButtonWidth - 15;
        float settingsButtonY = main.HEIGHT - settingsButtonHeight - 15;
        batch.draw(settingsButtonTexture, settingsButtonX, settingsButtonY, settingsButtonWidth, settingsButtonHeight);

        // Pin text placement
        float textWidth = main.WIDTH / 3;
        float textHeight = pinTextTexture.getHeight() * (textWidth / pinTextTexture.getWidth());
        float textX = 10;
        float textY = (main.HEIGHT - textHeight) / 2 + 150;
        batch.draw(pinTextTexture, textX, textY, textWidth, textHeight);

        // Players text placement, directly below the pin text
        float playersTextY = textY - textHeight - 20;
        batch.draw(playersTextTexture, textX, playersTextY, textWidth, textHeight);

        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
        startGameButtonTexture.dispose();
        exitButtonTexture.dispose();
        settingsButtonTexture.dispose();
        pinTextTexture.dispose();
        playersTextTexture.dispose();
    }
}
