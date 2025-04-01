package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import progark.mygdx.game.main;

public class LocalLeaderBoardView {
    private OrthographicCamera camera;
    private Texture background;
    private Texture leaderboardFrame;
    private Texture exitButton;
    private Texture leaderboardTitle;
    private BitmapFont playerFont;
    private Map<String, Integer> playerScoresMap = new HashMap<String, Integer>() {{
        put("Rebekka", 1000);
        put("Thea", 989);
        put("Marcus", 913);
    }};;
    private Rectangle exitButtonBounds;
    private Stage stage;


    public LocalLeaderBoardView() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
        stage = new Stage(new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));
        stage.getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        Gdx.input.setInputProcessor(stage);

        background = new Texture("gui/Backgrounds/Background1.png");
        leaderboardFrame = new Texture("gui/Backgrounds/LeaderboardFrame.png");
        exitButton = new Texture("gui/Buttons/ExitButton.png");
        leaderboardTitle = new Texture("gui/Titles/LeaderboardTitle.png");

        playerFont = new BitmapFont(Gdx.files.internal("gui/Fonts/jhenghei.fnt"));
        playerFont.getData().setScale(2.5f);

        exitButtonBounds = new Rectangle(100, 80, main.WIDTH / 2, 50);
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(background, 0, 0, main.WIDTH, main.HEIGHT);

        float frameWidth = main.WIDTH * 0.8f;
        float frameHeight = main.HEIGHT * 0.7f;
        float frameX = (main.WIDTH - frameWidth) / 2;
        float frameY = (main.HEIGHT - frameHeight) / 2 - 40;
        batch.draw(leaderboardFrame, frameX, frameY, frameWidth, frameHeight);

        float originalTitleWidth = leaderboardTitle.getWidth();
        float originalTitleHeight = leaderboardTitle.getHeight();
        float titleWidth = frameWidth * 1.2f;
        float titleHeight = (originalTitleHeight / originalTitleWidth) * titleWidth;
        float titleX = frameX + (frameWidth - titleWidth) / 2;
        float titleY = frameY + frameHeight + 10;
        batch.draw(leaderboardTitle, titleX, titleY, titleWidth, titleHeight);

        float buttonWidth = frameWidth * 0.6f;
        float buttonHeight = main.HEIGHT * 0.05f;
        float buttonX = frameX + (frameWidth - buttonWidth) / 2;
        float buttonY = frameY - buttonHeight - 40;
        batch.draw(exitButton, buttonX, buttonY, buttonWidth, buttonHeight);

        if (playerScoresMap != null) {
            float yPos = titleY - 120;
            int place = 1;

            // Sort the player scores by score (high to low)
            List<Map.Entry<String, Integer>> sortedScores = new ArrayList<>(playerScoresMap.entrySet());
            sortedScores.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));

            // Render each player's scores
            for (Map.Entry<String, Integer> entry : sortedScores) {
                String playerName = entry.getKey();
                int playerScore = entry.getValue();

                playerFont.draw(batch, String.valueOf(place), frameX + 60, yPos);
                playerFont.draw(batch, playerName, frameX + 180, yPos);
                playerFont.draw(batch, String.valueOf(playerScore), frameX + frameWidth - 200, yPos);

                yPos -= 80;
                place++;
            }
        }
        batch.end();
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    public void setMap(Map<String, Integer> playerScores) {
        this.playerScoresMap = playerScores;
    }

    public Rectangle getExitButtonBounds() {
        return exitButtonBounds;
    }

    public void dispose() {
        background.dispose();
        leaderboardTitle.dispose();
        leaderboardFrame.dispose();
        exitButton.dispose();
        stage.dispose();
    }

    public Stage getStage(){
        return this.stage;
    }

    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }
}
