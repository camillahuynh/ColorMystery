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
    private final Texture backgroundTexture;


    private final Texture holeTexture;
    private final Texture boardTexture;

    private final int numHolesPerGuess;
    private final int totalRows = 12;
    private final int keyPegHoleSize = 40;
    private final int codePegHoleSize = 100;

    public GameView(int numHolesPerGuess) {
        this.numHolesPerGuess = numHolesPerGuess;

        this.batch = new SpriteBatch();
        this.camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        backgroundTexture = new Texture("gui/Backgrounds/Background1.png");
        holeTexture = new Texture("gui/Pegs/PegHole.png");
        boardTexture = new Texture("gui/Pegs/Board.png");
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        drawBoard();
        batch.end();
    }

    private void drawBoard() {
        batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(boardTexture, 50, 75, Gdx.graphics.getWidth() - 100, Gdx.graphics.getHeight() - 150);

        int screenWidth = Gdx.graphics.getWidth();
        int screenHeight = Gdx.graphics.getHeight();

        int gapX = 30;
        int gapY = 50;

        int boardWidth = numHolesPerGuess * codePegHoleSize + (numHolesPerGuess - 1) * gapX;
        int startX = (screenWidth - boardWidth) / 2;

        int boardHeight = totalRows * codePegHoleSize + (totalRows - 1) * gapY;
        int startY = screenHeight - boardHeight - 200;

        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < numHolesPerGuess; col++) {
                int x = startX + col * (codePegHoleSize + gapX);
                int y = startY + (totalRows - 1 - row) * (codePegHoleSize + gapY);
                batch.draw(holeTexture, x, y, codePegHoleSize, codePegHoleSize);
            }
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
    }
}
