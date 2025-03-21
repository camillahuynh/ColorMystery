package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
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
    private String gamepin = "1234";
    private String[] players = {"Sindy", "Camilla", "Thea", "Anna", "Nathania", "Johanne"};

    private BitmapFont font;

    public LobbyView() {
        backgroundTexture = new Texture("gui/Backgrounds/Background2.png");
        lobbyTitleTexture = new Texture("gui/Titles/LobbyTitle.png");
        pinTextTexture = new Texture("gui/Texts/PinText.png");
        playersTextTexture = new Texture("gui/Texts/PlayersText.png");
        startGameButtonTexture = new Texture("gui/Buttons/StartGameButton.png");
        exitButtonTexture = new Texture("gui/Buttons/ExitButton.png");
        settingsButtonTexture = new Texture("gui/Buttons/SettingsButton.png");

        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);

        font = new BitmapFont();
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);

        float titleWidth = main.WIDTH;
        float titleHeight = lobbyTitleTexture.getHeight() * (titleWidth / lobbyTitleTexture.getWidth());
        float titleX = 0;
        float titleY = main.HEIGHT - titleHeight - 50;
        batch.draw(lobbyTitleTexture, titleX, titleY, titleWidth, titleHeight);

        float buttonWidth = main.WIDTH / 2;
        float buttonHeight = startGameButtonTexture.getHeight() * (buttonWidth / startGameButtonTexture.getWidth());
        float buttonX = (main.WIDTH - buttonWidth) / 2;

        float startButtonY = 100;
        batch.draw(startGameButtonTexture, buttonX, startButtonY, buttonWidth, buttonHeight);

        float exitButtonY = startButtonY - buttonHeight - 20;
        batch.draw(exitButtonTexture, buttonX, exitButtonY, buttonWidth, buttonHeight);

        float settingsButtonWidth = settingsButtonTexture.getWidth() / 10;
        float settingsButtonHeight = settingsButtonTexture.getHeight() / 12;
        float settingsButtonX = main.WIDTH - settingsButtonWidth - 15;
        float settingsButtonY = main.HEIGHT - settingsButtonHeight - 15;
        batch.draw(settingsButtonTexture, settingsButtonX, settingsButtonY, settingsButtonWidth, settingsButtonHeight);

        float textWidth = main.WIDTH / 2;
        float textHeight = pinTextTexture.getHeight() * (textWidth / pinTextTexture.getWidth());
        float textX = (main.WIDTH - textWidth) / 2;
        float textY = (main.HEIGHT - textHeight) / 2 + 150;
        batch.draw(pinTextTexture, textX, textY, textWidth, textHeight);

        // draw the pincode
        font.getData().setScale(2f);
        GlyphLayout layout = new GlyphLayout(font, gamepin);
        float pinTextX = textX + (textWidth - layout.width) / 2;
        float pinTextY = textY - 3;
        font.draw(batch, gamepin, pinTextX, pinTextY);

        float playersTextY = textY - textHeight*2 - 20;
        batch.draw(playersTextTexture, textX, playersTextY, textWidth, textHeight);

        // draw the players
        float playerY = playersTextY - 10;
        for (String player : players) {
            font.draw(batch, player, textX, playerY);
            playerY -= 30;
        }

        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
        startGameButtonTexture.dispose();
        exitButtonTexture.dispose();
        settingsButtonTexture.dispose();
        pinTextTexture.dispose();
        playersTextTexture.dispose();
        font.dispose();
    }
}
