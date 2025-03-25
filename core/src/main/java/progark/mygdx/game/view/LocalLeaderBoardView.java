package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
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
    private Map<String, Integer> playerScoresMap;
    private Rectangle exitButtonBounds;


    public LocalLeaderBoardView() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);

        background = new Texture("gui/Backgrounds/Background1.png");
        leaderboardFrame = new Texture("gui/Backgrounds/LeaderboardFrame.png");
        exitButton = new Texture("gui/Buttons/ExitButton.png");
        leaderboardTitle = new Texture("gui/Titles/LeaderboardTitle.png");

        playerFont = new BitmapFont(Gdx.files.internal("gui/Fonts/goudystoutFont.fnt"));
        playerFont.getData();

        exitButtonBounds = new Rectangle(100, 80, main.WIDTH / 2, 50);
    }

    public void render(SpriteBatch batch) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(background, 0, 0, main.WIDTH, main.HEIGHT);
        batch.draw(leaderboardFrame, 50, 200, 380, 500);
        batch.draw(leaderboardTitle, 70, 615, 340, 60);
        batch.draw(exitButton, 100, 80, main.WIDTH / 2, 50);

        if (playerScoresMap != null) {
            int yPos = 590;
            int place = 1;

            // Sort the player scores by score (high to low)
            List<Map.Entry<String, Integer>> sortedScores = new ArrayList<>(playerScoresMap.entrySet());
            sortedScores.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));

            // Render each player's scores
            for (Map.Entry<String, Integer> entry : sortedScores) {
                String playerName = entry.getKey();
                int playerScore = entry.getValue();

                playerFont.draw(batch, String.valueOf(place), 80, yPos);
                playerFont.draw(batch, playerName, 110, yPos);
                playerFont.draw(batch, String.valueOf(playerScore), 350, yPos);

                yPos -= 30;
                place++;
            }
        }
        batch.end();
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
    }
}
