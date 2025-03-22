package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import progark.mygdx.game.main;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class JoinGameView{
    private Texture backgroundTexture;
    private Texture joinGameTitle;
    private Texture joinButtonTexture;
    private OrthographicCamera camera;
    private TextField nicknameField;
    private TextField pinField;
    private Texture nicknameTexture;
    private Texture pinTexture;
    private Texture plainButtonTexture;
    private Texture settingsTexture;
    private Texture backButtonTexture;




    public JoinGameView(){

        backgroundTexture = new Texture("gui/Backgrounds/Background3.png");
        joinButtonTexture = new Texture("gui/Buttons/JoinButton.png");
        joinGameTitle = new Texture("gui/Titles/JoinGameTitle.png");
        nicknameTexture = new Texture("gui/Texts/NicknameText.png");
        pinTexture = new Texture("gui/Texts/PinText.png");
        plainButtonTexture = new Texture("gui/Buttons/PlainButton.png");
        settingsTexture = new Texture("gui/Buttons/SettingsButton.png");
        backButtonTexture = new Texture("gui/Buttons/BackButton.png");



        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);

    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);

        float titleWidth = main.WIDTH * 0.7f; // Scale relative to screen width
        float titleHeight = joinGameTitle.getHeight() * (titleWidth / joinGameTitle.getWidth()); // Maintain aspect ratio
        float titleX = (main.WIDTH - titleWidth) / 2;
        float titleY = main.HEIGHT - titleHeight - 50; // Moved down slightly
        batch.draw(joinGameTitle, titleX, titleY, titleWidth, titleHeight);

        float settingsWidth = main.WIDTH * 0.1f; // Scale relative to screen width
        float settingsHeight = settingsTexture.getHeight() * (settingsWidth / settingsTexture.getWidth()*0.8f); // Maintain aspect ratio
        float settingsX = main.WIDTH - settingsWidth - 20; // 20px padding from the right edge
        float settingsY = main.HEIGHT - settingsHeight - 15; // 20px padding from the top edge
        batch.draw(settingsTexture, settingsX, settingsY, settingsWidth, settingsHeight);

        // Back button in the top-left corner
        float backButtonWidth = main.WIDTH * 0.17f; // Scale relative to screen width
        float backButtonHeight = backButtonTexture.getHeight() * (backButtonWidth / backButtonTexture.getWidth()); // Maintain aspect ratio
        float backButtonX = 20; // Padding from the left edge
        float backButtonY = main.HEIGHT - backButtonHeight - 20; // Padding from the top edge
        batch.draw(backButtonTexture, backButtonX, backButtonY, backButtonWidth, backButtonHeight);


        // Nickname text
        float nicknameWidth = main.WIDTH * 0.5f;
        float nicknameHeight = nicknameTexture.getHeight() * (nicknameWidth / nicknameTexture.getWidth());
        float nicknameX = (main.WIDTH - nicknameWidth) / 2;
        float nicknameY = titleY - nicknameHeight - 50;
        batch.draw(nicknameTexture, nicknameX, nicknameY, nicknameWidth, nicknameHeight);

        // Nickname input button
        float plainButtonWidth = main.WIDTH * 0.6f;
        float plainButtonHeight = plainButtonTexture.getHeight() * (plainButtonWidth / plainButtonTexture.getWidth());
        float nicknameButtonX = (main.WIDTH - plainButtonWidth) / 2;
        float nicknameButtonY = nicknameY - plainButtonHeight - 20;

        // PIN text
        float pinWidth = main.WIDTH * 0.5f;
        float pinHeight = pinTexture.getHeight() * (pinWidth / pinTexture.getWidth());
        float pinX = (main.WIDTH - pinWidth) / 2;
        float pinY = nicknameButtonY - pinHeight - 50;
        batch.draw(pinTexture, pinX, pinY, pinWidth, pinHeight);

        batch.setColor(1, 1, 1, 0.8f);
        batch.draw(plainButtonTexture, nicknameButtonX, nicknameButtonY, plainButtonWidth, plainButtonHeight);

        // PIN input button
        float pinButtonY = pinY - plainButtonHeight - 20;
        batch.draw(plainButtonTexture, nicknameButtonX, pinButtonY, plainButtonWidth, plainButtonHeight);

        batch.setColor(1, 1, 1, 1);

        // Join button (further down)
        float joinButtonWidth = main.WIDTH * 0.6f;
        float joinButtonHeight = joinButtonTexture.getHeight() * (joinButtonWidth / joinButtonTexture.getWidth());
        float joinButtonX = (main.WIDTH - joinButtonWidth) / 2;
        float joinButtonY = pinButtonY - joinButtonHeight - 150; // Extra spacing

        batch.draw(joinButtonTexture, joinButtonX, joinButtonY, joinButtonWidth, joinButtonHeight);

        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
    }

}
