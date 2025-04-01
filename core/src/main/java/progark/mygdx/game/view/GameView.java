package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import progark.mygdx.game.main;

public class GameView {
    private SpriteBatch batch;
    private final OrthographicCamera camera;
    private final Stage stage;

    private final Texture colorMysteryLogo;
    private final Texture backgroundTexture;
    private final Texture backBtnTexture;
    private final Texture settingsBtnTexture;
    private final Texture holeTexture;
    private final Texture ringAroundHoleTexture;
    private final Texture boardTexture;
    private final Texture chooseColorTexture;
    private final Texture[] colorPegs;

    private final int pegSelectorSize = 100;
    private final int numHolesPerGuess;
    private final int totalRows = 12;
    private float codePegHoleSize;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public GameView(int numHolesPerGuess) {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
        stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));
        stage.getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        Gdx.input.setInputProcessor(stage);

        this.numHolesPerGuess = numHolesPerGuess;

        colorMysteryLogo = new Texture("gui/Titles/ColorMysteryLogo.png");
        backgroundTexture = new Texture("gui/Backgrounds/Background1.png");
        backBtnTexture = new Texture("gui/Buttons/BackButton.png");
        settingsBtnTexture = new Texture("gui/Buttons/SettingsButton.png");

        holeTexture = new Texture("gui/Pegs/PegHole.png");
        ringAroundHoleTexture = new Texture("gui/Pegs/BlackRing.png");
        boardTexture = new Texture("gui/Pegs/Board.png");
        chooseColorTexture = new Texture("gui/Pegs/SmallBoard.png");

        colorPegs = new Texture[]{
            new Texture("gui/Pegs/RedPeg.png"),
            new Texture("gui/Pegs/GreenPeg.png"),
            new Texture("gui/Pegs/BluePeg.png"),
            new Texture("gui/Pegs/YellowPeg.png"),
            new Texture("gui/Pegs/OrangePeg.png"),
            new Texture("gui/Pegs/PurplePeg.png"),
            new Texture("gui/Pegs/PinkPeg.png")
        };
    }

    public void render(SpriteBatch batch) {
        this.batch = batch;
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        drawInitialization();
        drawBoard();
        drawColorSelection();
        batch.end();
    }

    private void drawInitialization() {
        float backBtnWidth = main.WIDTH * 0.18f;
        float backBtnHeight = backBtnTexture.getHeight() * (backBtnWidth / backBtnTexture.getWidth());
        batch.draw(backBtnTexture, 15, main.HEIGHT - backBtnHeight - 10, backBtnWidth, backBtnHeight);

        float settingsBtnWidth = main.WIDTH * 0.09f;
        float settingsBtnHeight = settingsBtnTexture.getHeight() * (settingsBtnWidth / settingsBtnTexture.getWidth()) -10;
        batch.draw(settingsBtnTexture, main.WIDTH - settingsBtnWidth - 10, main.HEIGHT - settingsBtnHeight - 5, settingsBtnWidth, settingsBtnHeight);

        batch.draw(backgroundTexture, 0, 0, main.WIDTH, main.HEIGHT);
        batch.draw(colorMysteryLogo, 30, main.HEIGHT * 0.87f, main.WIDTH - 50, main.HEIGHT/14);
    }

    private void drawBoard() {
        batch.draw(boardTexture, 50, main.HEIGHT / 8f, main.WIDTH - 100, (main.HEIGHT / 4f) * 3);
        batch.draw(chooseColorTexture, 50, main.WIDTH / 20f, main.WIDTH - 100, main.WIDTH / 7f);

        float screenWidth = main.WIDTH;
        float screenHeight = main.HEIGHT;

        codePegHoleSize = main.HEIGHT / 25f;
        float keyPegHoleSize = screenHeight / 65f;
        float gapX = codePegHoleSize / 3;
        float gapY = codePegHoleSize / 2;

        float boardWidth = numHolesPerGuess * codePegHoleSize + (numHolesPerGuess - 1) * gapX;
        float startX = (screenWidth - boardWidth - 150) / 2;
        float startY = screenHeight / 7f;

        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < numHolesPerGuess; col++) {
                float x = startX + col * (codePegHoleSize + gapX);
                float y = startY + (totalRows - 1 - row) * (codePegHoleSize + gapY);
                batch.draw(holeTexture, x, y, codePegHoleSize, codePegHoleSize);

                // Draw highlight ring if this is the selected hole
                if (row == selectedRow && col == selectedCol) {
                    float ringSize = codePegHoleSize + 10;
                    batch.draw(ringAroundHoleTexture, x - 5, y - 5, ringSize, ringSize);
                }
            }
            float y = startY + (totalRows - 1 - row) * (codePegHoleSize + gapY);
            drawKeyPegs(startX + boardWidth + 50, y, row, codePegHoleSize, keyPegHoleSize);
        }
    }

    private void drawKeyPegs(float startX, float startY, int row, float codePegHoleSize, float keyPegHoleSize) {
        int pegsInRow = (numHolesPerGuess == 4) ? 2 : 3;
        float xBase = startX;
        float yBase = startY + (codePegHoleSize - keyPegHoleSize);

        for (int i = 0; i < numHolesPerGuess; i++) {
            float x = xBase + (i % pegsInRow) * (keyPegHoleSize + 10);
            float y = yBase - (i / pegsInRow) * (keyPegHoleSize + 10);
            batch.draw(holeTexture, x, y, keyPegHoleSize, keyPegHoleSize);
        }
    }

    private void drawColorSelection() {
        float screenWidth = main.WIDTH;
        int spacing = 40;
        int totalWidth = colorPegs.length * (int)codePegHoleSize + (colorPegs.length - 1) * spacing;
        float startX = (screenWidth - totalWidth) / 2f;
        int y = 80;

        for (int i = 0; i < colorPegs.length; i++) {
            float x = startX + i * (codePegHoleSize + spacing);
            batch.draw(colorPegs[i], x, y, codePegHoleSize, codePegHoleSize);
        }
    }

    public Stage getStage() {
        return this.stage;
    }

    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    public void dispose() {
        batch.dispose();
        holeTexture.dispose();
        ringAroundHoleTexture.dispose();
        boardTexture.dispose();
        backgroundTexture.dispose();
        for (Texture peg : colorPegs) {
            peg.dispose();
        }
    }

    public OrthographicCamera getCamera() {
        return camera;
    }

    public void setSelectedHole(int row, int col) {
        this.selectedRow = row;
        this.selectedCol = col;
    }
}
