package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import progark.mygdx.game.model.DecodingBoard;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Mode.Mode;
import progark.mygdx.game.model.PegCombination.Peg.CodePeg;
import progark.mygdx.game.model.PegCombination.PegCombination;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.view.GameView;
import progark.mygdx.game.states.GamePlayState;

public class GameController extends InputAdapter {
    private final GamePlayState gameState;
    private final Game game;
    private final Player player;
    private final DecodingBoard board;
    private final GameView gameView;

    private final int totalRows = 12;
    private float codePegHoleSize;
    private float gapX;
    private float gapY;
    private float startX;
    private float startY;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public GameController(GamePlayState gameState, Mode mode, Player player) {
        this.gameState = gameState;
        this.game = new Game(mode);
        this.player = player;
        this.board = new DecodingBoard(game, player);
        this.game.addDecodingBoard(board);
        this.gameView = new GameView(mode.getNumPegs());

        Gdx.input.setInputProcessor(this);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();
        codePegHoleSize = screenHeight / 25f;
        gapX = codePegHoleSize / 3;
        gapY = codePegHoleSize / 2;
        float boardWidth = mode.getNumPegs() * codePegHoleSize + (mode.getNumPegs() - 1) * gapX;
        startX = (screenWidth - boardWidth - 150) / 2;
        startY = screenHeight / 7f;
    }

    public void update(float dt) {
        gameView.getStage().act(dt);
    }

    public void render(SpriteBatch batch) {
        gameView.render(batch);
        gameView.getStage().draw();
    }

    public void resize(int width, int height) {
        gameView.resize(width, height);
    }

    public void dispose() {
        gameView.dispose();
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        Vector3 touchPos = new Vector3(screenX, screenY, 0);
        gameView.getCamera().unproject(touchPos);

        if (checkHoleSelection(touchPos.x, touchPos.y)) return true;

        return false;
    }

    private boolean checkHoleSelection(float x, float y) {
        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < game.getMode().getNumPegs(); col++) {
                float holeX = startX + col * (codePegHoleSize + gapX);
                float holeY = startY + (totalRows - 1 - row) * (codePegHoleSize + gapY);

                if (x >= holeX && x <= holeX + codePegHoleSize && y >= holeY && y <= holeY + codePegHoleSize) {
                    selectedRow = row;
                    selectedCol = col;
                    gameView.setSelectedHole(row, col);
                    return true;
                }
            }
        }
        return false;
    }
}
