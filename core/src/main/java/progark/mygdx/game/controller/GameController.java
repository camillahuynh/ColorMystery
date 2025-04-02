package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import java.util.Objects;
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
        this.gameView = new GameView(mode.getNumPegs(), game.getAvailableColors());

        Gdx.input.setInputProcessor(this);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();
        codePegHoleSize = screenHeight / 25f;
        gapX = codePegHoleSize / 3;
        gapY = codePegHoleSize / 2;
        float boardWidth = mode.getNumPegs() * codePegHoleSize + (mode.getNumPegs() - 1) * gapX;
        startX = (screenWidth - boardWidth - 150) / 2;
        startY = screenHeight / 7f;

        selectedRow = 0;
        selectedCol = -1;
        gameView.setSelectedHole(-1, -1);
    }

    public void update(float dt) {
        gameView.setPegRows(board.getCodePegs());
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
        if (checkColorSelection(touchPos.x, touchPos.y)) return true;
        return checkGuessButtonPress(touchPos.x, touchPos.y);
    }

    private boolean checkGuessButtonPress(float x, float y) {
        if (selectedRow == -1 || board.getCodePegs().size() <= selectedRow) return false;

        PegCombination currentRow = board.getCodePegs().get(selectedRow);
        boolean isRowFilled = currentRow.getPegCombination().stream().allMatch(Objects::nonNull);
        if (!isRowFilled) return false;

        float buttonX = gameView.getGuessButtonX();
        float buttonY = gameView.getGuessButtonY();
        float buttonWidth = gameView.getGuessButtonWidth();
        float buttonHeight = gameView.getGuessButtonHeight();

        if (x >= buttonX && x <= buttonX + buttonWidth && y >= buttonY && y <= buttonY + buttonHeight) {
            // Create a completely new PegCombination with new CodePeg objects
            PegCombination completedRow = new PegCombination(game.getMode().getNumPegs());
            for (int i = 0; i < game.getMode().getNumPegs(); i++) {
                CodePeg originalPeg = (CodePeg) currentRow.getPegCombination().get(i);
                if (originalPeg != null) {
                    CodePeg newPeg = new CodePeg(originalPeg.getColor().getColorName());
                    completedRow.setPegPosition(newPeg, i);
                }
            }

            // Submit the completed row
            board.addCodePegCombination(completedRow);

            // Clear the old row and add a new empty one
            board.getCodePegs().remove(selectedRow);
            board.getCodePegs().add(selectedRow, completedRow);

            // Move to next row and ensure it's empty
            selectedRow++;
            selectedCol = -1;

            // Create a new empty row if needed
            if (selectedRow < totalRows) {
                while (board.getCodePegs().size() <= selectedRow) {
                    board.getCodePegs().add(new PegCombination(game.getMode().getNumPegs()));
                }
                // Replace the new row width an emty one
                PegCombination emptyRow = new PegCombination(game.getMode().getNumPegs());
                if (board.getCodePegs().size() > selectedRow) {
                    board.getCodePegs().remove(selectedRow);
                }
                board.getCodePegs().add(selectedRow, emptyRow);
            }

            gameView.setSelectedHole(-1, -1);
            gameView.setPegRows(board.getCodePegs());

            if (board.isSolved() || selectedRow >= totalRows) {
                Gdx.app.log("Game", board.isSolved() ? "Solved!" : "Game Over");
            }

            return true;
        }

        return false;
    }

    private boolean checkHoleSelection(float x, float y) {
        if (selectedRow < 0 || selectedRow >= totalRows) return false;

        for (int col = 0; col < game.getMode().getNumPegs(); col++) {
            float holeX = startX + col * (codePegHoleSize + gapX);
            float holeY = startY + (totalRows - 1 - selectedRow) * (codePegHoleSize + gapY);

            if (x >= holeX && x <= holeX + codePegHoleSize && y >= holeY && y <= holeY + codePegHoleSize) {
                selectedCol = col;
                gameView.setSelectedHole(selectedRow, col);
                return true;
            }
        }
        return false;
    }

    //Todo: Look at this again after availableColors are fixed
    private boolean checkColorSelection(float x, float y) {
        if (selectedRow == -1 || selectedCol == -1) return false;

        float screenWidth = Gdx.graphics.getWidth();
        int spacing = 40;
        int colorCount = game.getAvailableColors().size();
        float totalWidth = colorCount * (codePegHoleSize) + (colorCount - 1) * spacing;
        float startX = (screenWidth - totalWidth) / 2f;
        float yPos = 80;

        for (int i = 0; i < colorCount; i++) {
            float xPeg = startX + i * (codePegHoleSize + spacing);
            if (x >= xPeg && x <= xPeg + codePegHoleSize && y >= yPos && y <= yPos + codePegHoleSize) {
                String selectedColor = game.getAvailableColors().get(i);
                PegCombination currentRow;

                while (board.getCodePegs().size() <= selectedRow) {
                    board.getCodePegs().add(new PegCombination(game.getMode().getNumPegs()));
                }
                currentRow = board.getCodePegs().get(selectedRow);
                currentRow.setPegPosition(new CodePeg(selectedColor), selectedCol);
                gameView.setPegRows(board.getCodePegs());
                return true;
            }
        }
        return false;
    }
}
