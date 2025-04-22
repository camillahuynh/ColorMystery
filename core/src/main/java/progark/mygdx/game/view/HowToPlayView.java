package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import progark.mygdx.game.main;

public class HowToPlayView {
    private Texture backgroundTexture;
    private Texture tutorialTitleTexture;
    private Texture settingsButtonTexture;
    private Texture backButtonTexture;
    private Rectangle settingsButtonBounds;
    private Rectangle backButtonBounds;
    private BitmapFont font;
    private Texture backgroundTexture, tutorialTitleTexture, settingsButtonTexture, backButtonTexture, gameStartTexture, guessTexture, responseTexture, youWinTexture;
    private Texture nextButtonTexture;

    private Rectangle settingsButtonBounds, backButtonBounds, nextButtonBounds;

    private boolean isSettingsButtonPressed = false;
    private boolean isBackButtonPressed = false;
    private OrthographicCamera camera;
    private Stage stage;
    private Texture[] tutorialImages;
    private int currentSlide = 0;
    private final Color buttonNormalColor = new Color(1, 1, 1, 1);
    private final Color buttonSelectedColor = new Color(0.6f, 0.6f, 0.6f, 1);

    public HowToPlayView(OrthographicCamera camera) {
        // Load the textures (images)
        backgroundTexture = new Texture("gui/Backgrounds/Background3.png");
        tutorialTitleTexture = new Texture("gui/Titles/TutorialTitle.png");
        settingsButtonTexture = new Texture("gui/Buttons/SettingsButton.png");
        backButtonTexture = new Texture("gui/Buttons/BackButton.png");
        gameStartTexture = new Texture("gui/Backgrounds/GameStart.png");
        guessTexture = new Texture("gui/Backgrounds/Guess.png");
        responseTexture = new Texture("gui/Backgrounds/Response.png");
        youWinTexture = new Texture("gui/Backgrounds/YouWin.png");
        nextButtonTexture = new Texture("gui/Buttons/NextBtn.png");
        tutorialImages = new Texture[]{gameStartTexture, guessTexture, responseTexture, youWinTexture};

        // Setting up camera
        this.camera = camera;
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
        stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));
        stage.getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont(Gdx.files.internal("gui/Fonts/jhenghei.fnt"));
        font.setColor(Color.WHITE);
        font.getData().setScale(1.9f);
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);

        // Size and placing of title
        float titleWidth = main.WIDTH * 0.7f;
        float titleHeight = tutorialTitleTexture.getHeight() * (titleWidth / tutorialTitleTexture.getWidth());
        float titleX = (main.WIDTH - titleWidth) / 2;
        float titleY = (main.HEIGHT/6)*5;
        batch.draw(tutorialTitleTexture, titleX, titleY, titleWidth, titleHeight);

        // Size and placing of backbutton
        float backButtonWidth = main.WIDTH * 0.18f;
        float backBtnHeight = backButtonTexture.getHeight() * (backButtonWidth / backButtonTexture.getWidth());

        // Placing the images
        Texture currentImage = tutorialImages[currentSlide];
        float imageWidth = main.WIDTH * 0.5f;
        float aspectRatio = currentImage.getHeight() / (float) currentImage.getWidth();
        float imageHeight = imageWidth * aspectRatio * 0.9f;
        float imageX = (main.WIDTH - imageWidth) / 2f;
        float imageY = titleY - imageHeight - 40;
        batch.draw(currentImage, imageX, imageY, imageWidth, imageHeight);

        if (currentSlide < tutorialImages.length - 1) {
            float nextBtnWidth = main.WIDTH * 0.4f;
            float nextBtnHeight = nextButtonTexture.getHeight() * (nextBtnWidth / nextButtonTexture.getWidth());
            float nextBtnX = (main.WIDTH - imageWidth) / 2f;
            float nextBtnY = 100;
            batch.draw(nextButtonTexture, nextBtnX, nextBtnY, nextBtnWidth, nextBtnHeight);

            nextButtonBounds = new Rectangle(nextBtnX, nextBtnY, nextBtnWidth, nextBtnHeight);
        }

        String[] tutorialTexts = {
            "Guess the correct color combination by selecting a hole and choosing a color peg for that spot. To change a color peg, simply click on the hole you want to change and pick a new color.",

            "Once you've filled all holes in the current row, a Guess button will appear.",

            "After each guess, you'll receive feedback: a white peg means the color is correct but in the wrong position; a black peg means both color and position are correct.",

            "You have 12 attempts to crack the code. Good luck!"
        };

        String currentText = tutorialTexts[currentSlide];

        float textAreaWidth = main.WIDTH * 0.8f;
        float textX = (main.WIDTH - textAreaWidth) / 2f;
        float textY = imageY - 30;

        font.draw(batch, currentText, textX, textY, textAreaWidth, Align.center, true);

        if (isBackButtonPressed) {
            batch.setColor(buttonSelectedColor);
        } else {
            batch.setColor(buttonNormalColor);
        }

        batch.draw(backButtonTexture, 15, main.HEIGHT - backBtnHeight - 10, backButtonWidth, backBtnHeight);
        batch.setColor(buttonNormalColor);

        // Size and placing of settingsbutton
        float settingsButtonWidth = main.WIDTH * 0.09f;
        float settingsBtnHeight = settingsButtonTexture.getHeight() * (settingsButtonWidth / settingsButtonTexture.getWidth()) -10;
        if (isSettingsButtonPressed) {
            batch.setColor(buttonSelectedColor);
        } else {
            batch.setColor(buttonNormalColor);
        }
        batch.draw(settingsButtonTexture, main.WIDTH - settingsButtonWidth - 10, main.HEIGHT - settingsBtnHeight - 5, settingsButtonWidth, settingsBtnHeight);
        batch.setColor(buttonNormalColor);


        // Initialize button bounds
        settingsButtonBounds = new Rectangle(main.WIDTH - settingsButtonWidth - 10, main.HEIGHT - settingsBtnHeight - 5, settingsButtonWidth, settingsBtnHeight);
        backButtonBounds = new Rectangle(15, main.HEIGHT - backBtnHeight - 10, backButtonWidth, backBtnHeight);

        batch.end();
    }

    public Rectangle getBackButtonBounds() {
        return backButtonBounds;
    }
    public Rectangle getSettingsButtonBounds() {
        return settingsButtonBounds;
    }
    public void setBackButtonPressed(boolean pressed){
        this.isBackButtonPressed = pressed;
    }
    public void setSettingsButtonPressed(boolean pressed){
        this.isSettingsButtonPressed = pressed;
    }

    public Rectangle getNextButtonBounds(){
        return nextButtonBounds;
    }

    public void nextSlide() {
        if (currentSlide < tutorialImages.length - 1) {
            currentSlide++;
        }
    }

    public void dispose() {
        backgroundTexture.dispose();
        settingsButtonTexture.dispose();
        tutorialTitleTexture.dispose();
        backButtonTexture.dispose();
    }

    public Stage getStage(){
        return this.stage;
    }
}
