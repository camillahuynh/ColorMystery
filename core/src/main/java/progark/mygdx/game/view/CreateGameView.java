package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import progark.mygdx.game.main;

public class CreateGameView {
    private OrthographicCamera camera;
    private Texture backgroundTexture;
    private Texture backBtnTexture;
    private Texture settingsBtnTexture;
    private Texture titleTexture;
    private Texture nicknameTexture;
    private Texture plainBtnTexture;
    private Texture easyBtnTexture;
    private Texture mediumBtnTexture;
    private Texture hardBtnTexture;
    private Texture timeModeTexture;
    private Texture classicModeTexture;
    private Texture singleBtnTexture;
    private Texture multiBtnTexture;
    private Texture createBtnTexture;
    private Texture levelTexture;
    private Texture modeTexture;

    public CreateGameView() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);

        backgroundTexture = new Texture("gui/Backgrounds/Background1.png");
        backBtnTexture = new Texture("gui/Buttons/BackButton.png");
        settingsBtnTexture = new Texture("gui/Buttons/SettingsButton.png");
        titleTexture = new Texture("gui/Titles/CreateGameTitle.png");
        plainBtnTexture = new Texture("gui/Buttons/PlainButton.png");
        easyBtnTexture = new Texture("gui/Buttons/EasyButton.png");
        mediumBtnTexture = new Texture("gui/Buttons/MediumButton.png");
        hardBtnTexture = new Texture("gui/Buttons/HardButton.png");
        timeModeTexture = new Texture("gui/Buttons/TimeModeButton.png");
        classicModeTexture = new Texture("gui/Buttons/ClassicModeButton.png");
        singleBtnTexture = new Texture("gui/Buttons/SinglePlayerButton.png");
        multiBtnTexture = new Texture("gui/Buttons/MultiplayerButton.png");
        createBtnTexture = new Texture("gui/Buttons/CreateGameButton.png");
        nicknameTexture = new Texture("gui/Texts/NicknameText.png");
        modeTexture = new Texture("gui/Texts/ModeText.png");
        levelTexture = new Texture("gui/Texts/LevelText.png");
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);

        float titleWidth = main.WIDTH;
        float titleHeight = titleTexture.getHeight() * (titleWidth / titleTexture.getWidth()) - 20;
        float titleX = 0;
        float titleY = main.HEIGHT - titleHeight - 45;
        batch.draw(titleTexture, titleX, titleY, titleWidth, titleHeight);

        float nicknameWidth = main.WIDTH * 0.3f;
        float nicknameHeight = nicknameTexture.getHeight() * (nicknameWidth / nicknameTexture.getWidth());
        float nicknameX = (main.WIDTH - nicknameWidth) / 2;
        float nicknameY = main.HEIGHT - titleHeight - 110;
        batch.draw(nicknameTexture, nicknameX, nicknameY, nicknameWidth, nicknameHeight);

        float plainBtnWidth = main.WIDTH * 0.6f;
        float plainBtnHeight = plainBtnTexture.getHeight() * (plainBtnWidth / plainBtnTexture.getWidth());
        float plainBtnX = (main.WIDTH - plainBtnWidth) / 2;
        float plainBtnY = nicknameY - plainBtnHeight - 10;
        batch.draw(plainBtnTexture, plainBtnX, plainBtnY, plainBtnWidth, plainBtnHeight);

        float modeTextWidth = main.WIDTH * 0.18f;
        float modeTextHeight = modeTexture.getHeight() * (modeTextWidth / modeTexture.getWidth());
        float modeTextX = (main.WIDTH - modeTextWidth) / 2;
        float modeTextY = plainBtnY - modeTextHeight - 40;
        batch.draw(modeTexture, modeTextX, modeTextY, modeTextWidth, modeTextHeight);

        float buttonWidth = main.WIDTH * 0.31f;
        float buttonHeight = timeModeTexture.getHeight() * (buttonWidth / timeModeTexture.getWidth());
        float buttonSpacing = 10f;
        float modeTotalWidth = 2 * buttonWidth + buttonSpacing;
        float startXMode = (main.WIDTH - modeTotalWidth) / 2;
        float modeY = modeTextY - buttonHeight - 10;

        batch.draw(timeModeTexture, startXMode, modeY, buttonWidth, buttonHeight);
        batch.draw(classicModeTexture, startXMode + buttonWidth + buttonSpacing, modeY, buttonWidth, buttonHeight);

        float levelTextWidth = main.WIDTH * 0.2f;
        float levelTextHeight = levelTexture.getHeight() * (levelTextWidth / levelTexture.getWidth());
        float levelTextX = (main.WIDTH - levelTextWidth) / 2;
        float levelTextY = modeY - levelTextHeight - 40;
        batch.draw(levelTexture, levelTextX, levelTextY, levelTextWidth, levelTextHeight);

        float difficultyY = levelTextY - buttonHeight - 10;
        float difficultyTotalWidth = 3 * buttonWidth + 2 * buttonSpacing;
        float startXDiff = (main.WIDTH - difficultyTotalWidth) / 2;
        batch.draw(easyBtnTexture, startXDiff, difficultyY, buttonWidth, buttonHeight);
        batch.draw(mediumBtnTexture, startXDiff + buttonWidth + buttonSpacing, difficultyY, buttonWidth, buttonHeight);
        batch.draw(hardBtnTexture, startXDiff + 2 * (buttonWidth + buttonSpacing), difficultyY, buttonWidth, buttonHeight);

        float playerY = difficultyY - buttonHeight - 60;
        batch.draw(singleBtnTexture, startXMode, playerY, buttonWidth, buttonHeight);
        batch.draw(multiBtnTexture, startXMode + buttonWidth + buttonSpacing, playerY, buttonWidth, buttonHeight);

        float createButtonWidth = main.WIDTH * 0.45f;
        float createButtonHeight = createBtnTexture.getHeight() * (createButtonWidth / createBtnTexture.getWidth());
        float createButtonX = (main.WIDTH - createButtonWidth) / 2;
        float createButtonY = playerY - createButtonHeight - 50;
        batch.draw(createBtnTexture, createButtonX, createButtonY, createButtonWidth, createButtonHeight);

        float backBtnWidth = main.WIDTH * 0.18f;
        float backBtnHeight = backBtnTexture.getHeight() * (backBtnWidth / backBtnTexture.getWidth());
        batch.draw(backBtnTexture, 15, main.HEIGHT - backBtnHeight - 10, backBtnWidth, backBtnHeight);

        float settingsBtnWidth = main.WIDTH * 0.09f;
        float settingsBtnHeight = settingsBtnTexture.getHeight() * (settingsBtnWidth / settingsBtnTexture.getWidth()) -10;
        batch.draw(settingsBtnTexture, main.WIDTH - settingsBtnWidth - 10, main.HEIGHT - settingsBtnHeight - 5, settingsBtnWidth, settingsBtnHeight);

        batch.end();
    }

    public void dispose() {
        backgroundTexture.dispose();
        titleTexture.dispose();
        backBtnTexture.dispose();
        settingsBtnTexture.dispose();
        plainBtnTexture.dispose();
        easyBtnTexture.dispose();
        mediumBtnTexture.dispose();
        hardBtnTexture.dispose();
        timeModeTexture.dispose();
        classicModeTexture.dispose();
        singleBtnTexture.dispose();
        multiBtnTexture.dispose();
        createBtnTexture.dispose();
        nicknameTexture.dispose();
        modeTexture.dispose();
        levelTexture.dispose();
    }
}
