package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import progark.mygdx.game.main;

public class LeaderBoardView {
    private OrthographicCamera camera;
    private Texture background;
    private Texture leaderboardFrame;
    private Texture exitButton;
    private Texture leaderboardTitle;
    private BitmapFont playerFont;
    private ScrollPane scrollPane;
    private Table scoresTable;
    private Skin skin;
    private Map<String, Integer> playerScoresMap;
    private Rectangle exitButtonBounds;
    private Boolean isExitButtonPressed = false;
    private Stage stage;


    public LeaderBoardView(OrthographicCamera camera) {
        this.camera = camera;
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

        skin = new Skin(); // Du kan legge til mer til denne om du har tid, men holder for nå

        Label.LabelStyle labelStyle = new Label.LabelStyle(playerFont, com.badlogic.gdx.graphics.Color.WHITE);
        skin.add("default", labelStyle);

        scoresTable = new Table();
        scoresTable.top(); // gjør at det starter å tegne fra toppen
        scoresTable.pad(20);
        scoresTable.defaults().pad(10).left();

        scrollPane = new ScrollPane(scoresTable);
        scrollPane.setScrollingDisabled(true, false); // Kun vertikal scrolling
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollbarsOnTop(true);
        scrollPane.setOverscroll(false, false);

        // Plasser scrollPane inni rammen (samme som leaderboardFrame)
        float frameWidth = main.WIDTH * 0.8f;
        float frameHeight = main.HEIGHT * 0.7f;
        float frameX = (main.WIDTH - frameWidth) / 2;
        float frameY = (main.HEIGHT - frameHeight) / 2;
        scrollPane.setBounds(frameX + 30, frameY + 30, frameWidth - 60, frameHeight - 60); // Litt padding

        stage.addActor(scrollPane);

        float buttonWidth = main.WIDTH / 2;
        float buttonHeight = exitButton.getHeight() * (buttonWidth / exitButton.getWidth());
        float buttonX = (main.WIDTH - buttonWidth) / 2;
        float buttonY = (main.HEIGHT - main.HEIGHT * 0.9f) - buttonHeight;
        exitButtonBounds = new Rectangle(buttonX, buttonY, buttonWidth, buttonHeight);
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
        float frameY = (main.HEIGHT - frameHeight) / 2;
        batch.draw(leaderboardFrame, frameX, frameY, frameWidth, frameHeight);

        float originalTitleWidth = leaderboardTitle.getWidth();
        float originalTitleHeight = leaderboardTitle.getHeight();
        float titleWidth = frameWidth * 1.2f;
        float titleHeight = (originalTitleHeight / originalTitleWidth) * titleWidth;
        float titleX = frameX + (frameWidth - titleWidth) / 2;
        float titleY = frameY + frameHeight;
        batch.draw(leaderboardTitle, titleX, titleY, titleWidth, titleHeight);

        if (isExitButtonPressed) {
            batch.setColor(0.6f, 0.6f, 0.6f, 1);
        } else {
            batch.setColor(1, 1, 1, 1);
        }
        batch.draw(exitButton, exitButtonBounds.x, exitButtonBounds.y, exitButtonBounds.width, exitButtonBounds.height);
        batch.setColor(1, 1, 1, 1);

        batch.end();
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    public void setMap(Map<String, Integer> playerScores) {
        this.playerScoresMap = playerScores;
        scoresTable.clearChildren();

        List<Map.Entry<String, Integer>> sortedScores = new ArrayList<>(playerScores.entrySet());
        sortedScores.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));

        int place = 1;
        for (Map.Entry<String, Integer> entry : sortedScores) {
            String playerName = entry.getKey();
            Integer playerScore = entry.getValue();

            Label placeLabel = new Label(place + ".", skin);
            Label nameLabel = new Label(playerName, skin);
            Label scoreLabel = new Label(String.valueOf(playerScore), skin);

            scoresTable.add(placeLabel).width(100);
            scoresTable.add(nameLabel).width(300);
            scoresTable.add(scoreLabel).width(100).right();
            scoresTable.row();

            place++;
        }
    }

    public Rectangle getExitButtonBounds() {
        return exitButtonBounds;
    }

    public void setExitButtonPressed(boolean pressed) {
        isExitButtonPressed = pressed;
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
