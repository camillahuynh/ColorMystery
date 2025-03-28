package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GameView implements Screen {
    private final SpriteBatch batch;
    private final OrthographicCamera camera;
    private final Texture colorMysteryLogo;
    private final Texture backgroundTexture;
    private final Texture backButtonTexture;
    private final Texture settingsButtonTexture;

    private final Texture holeTexture;
    private final Texture boardTexture;
    private final Texture chooseColorTexture;
    private final Texture[] colorPegs;

    private final int pegSelectorSize = 100;
    private final int numHolesPerGuess;
    private final int totalRows = 12;

    public GameView(int numHolesPerGuess) {
        this.numHolesPerGuess = numHolesPerGuess;

        this.batch = new SpriteBatch();
        this.camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        colorMysteryLogo = new Texture("gui/Titles/ColorMysteryLogo.png");
        backgroundTexture = new Texture("gui/Backgrounds/Background1.png");
        backButtonTexture = new Texture("gui/Buttons/BackButton.png");
        settingsButtonTexture = new Texture("gui/Buttons/SettingsButton.png");

        holeTexture = new Texture("gui/Pegs/PegHole.png");
        boardTexture = new Texture("gui/Pegs/Board.png");
        chooseColorTexture = new Texture("gui/Pegs/SmallBoard.png");

        colorPegs = new Texture[] {
            new Texture("gui/Pegs/RedPeg.png"),
            new Texture("gui/Pegs/GreenPeg.png"),
            new Texture("gui/Pegs/BluePeg.png"),
            new Texture("gui/Pegs/YellowPeg.png"),
            new Texture("gui/Pegs/OrangePeg.png"),
            new Texture("gui/Pegs/PurplePeg.png"),
            new Texture("gui/Pegs/PinkPeg.png")
        };
    }

    @Override
    public void render(float delta) {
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
        float backBtnWidth = Gdx.graphics.getWidth()/8;
        float backBtnHeight = 130;

        float settingsBtnWidth = Gdx.graphics.getWidth()/10;
        float settingsBtnHeight = Gdx.graphics.getWidth()/10;

        batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(colorMysteryLogo, 30, (Gdx.graphics.getHeight()/7)*6, Gdx.graphics.getWidth()-50, 200);
        batch.draw(backButtonTexture, 15, Gdx.graphics.getHeight() - backBtnHeight - 10, backBtnWidth, backBtnHeight);
        batch.draw(settingsButtonTexture, Gdx.graphics.getWidth() - settingsBtnWidth - 10, Gdx.graphics.getHeight() - settingsBtnHeight - 5, settingsBtnWidth, settingsBtnHeight);

    }

    private void drawBoard() {
        batch.draw(boardTexture, 50, Gdx.graphics.getHeight()/8, Gdx.graphics.getWidth() - 100, (Gdx.graphics.getHeight()/4)*3);
        batch.draw(chooseColorTexture, 50, Gdx.graphics.getWidth()/20, Gdx.graphics.getWidth() - 100, Gdx.graphics.getWidth()/7);

        int screenWidth = Gdx.graphics.getWidth();
        int screenHeight = Gdx.graphics.getHeight();

        int codePegHoleSize = screenHeight / 25;
        int keyPegHoleSize = screenHeight / 65;
        int gapX = codePegHoleSize / 3;
        int gapY = codePegHoleSize / 2;

        int boardWidth = numHolesPerGuess * codePegHoleSize + (numHolesPerGuess - 1) * gapX;
        int startX = (screenWidth - boardWidth - 150) / 2;

        int boardHeight = totalRows * codePegHoleSize + (totalRows - 1) * gapY;
        int startY = screenHeight/7;

        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < numHolesPerGuess; col++) {
                int x = startX + col * (codePegHoleSize + gapX);
                int y = startY + (totalRows - 1 - row) * (codePegHoleSize + gapY);
                batch.draw(holeTexture, x, y, codePegHoleSize, codePegHoleSize);
            }
            drawKeyPegs(startX + boardWidth + 50, startY + row * (codePegHoleSize + gapY), row, codePegHoleSize, keyPegHoleSize);
        }
    }

    private void drawKeyPegs(int startX, int startY, int row, int codePegHoleSize, int keyPegHoleSize) {
        int pegsInRow = (numHolesPerGuess == 4) ? 2 : (numHolesPerGuess == 5 ? 3 : 3);
        int pegsInColumn = numHolesPerGuess / pegsInRow;

        int xBase = startX;
        int yBase = startY + (codePegHoleSize - keyPegHoleSize);

        for (int i = 0; i < numHolesPerGuess; i++) {
            int x = xBase + (i % pegsInRow) * (keyPegHoleSize + 10);
            int y = yBase - (i / pegsInRow) * (keyPegHoleSize + 10);
            batch.draw(holeTexture, x, y, keyPegHoleSize, keyPegHoleSize);
        }
    }

    private void drawColorSelection() {
        int screenWidth = Gdx.graphics.getWidth();
        int screenHeight = Gdx.graphics.getHeight();

        int spacing = 40;
        int totalWidth = colorPegs.length * pegSelectorSize + (colorPegs.length - 1) * spacing;
        int startX = (screenWidth - totalWidth) / 2;
        int y = 80;

        for (int i = 0; i < colorPegs.length; i++) {
            int x = startX + i * (pegSelectorSize + spacing);
            batch.draw(colorPegs[i], x, y, pegSelectorSize, pegSelectorSize);
        }
    }

    @Override public void resize(int width, int height) {}
    @Override public void show() {}
    @Override public void hide() {}
    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void dispose() {
        batch.dispose();
        holeTexture.dispose();
        boardTexture.dispose();
        backgroundTexture.dispose();
        for (Texture peg : colorPegs) {
            peg.dispose();
        }
    }
}
