package progark.mygdx.game.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;

import java.awt.Rectangle;

public class StartMenuView {
    private Texture backgroundTexture;
    private Texture joinGameButton;
    private Rectangle joinGameButtonBounds;
    private Texture newGameButton;
    private Rectangle newGameButtonBounds;
    private Texture tutorialButton;
    private Rectangle tutorialButtonBounds;
    private Texture settingsButton;
    private Rectangle settingsButtonBounds;
    private OrthographicCamera cam;

    public StartMenuView (OrthographicCamera cam) {
        this.cam = cam;
        this.backgroundTexture = new Texture("HomePage.png");
        this.joinGameButton = new Texture("JoinGameButton.png");
        this.newGameButton = new Texture("NewGameButton.png");
        this.tutorialButton = new Texture("TutorialButton.png");
        this.settingsButton = new Texture("SettingsButton.png");

        // Calculate bounds and assign them
        joinGameButtonBounds = new Rectangle();

        newGameButtonBounds = new Rectangle();

        tutorialButtonBounds = new Rectangle();

        settingsButtonBounds = new Rectangle();


        /*public void render(SpriteBatch spriteBatch) {

        }*/



        // Provide a way for the controller to access the bounds
        public Rectangle getJoinGameButtonBounds() {
            return joinGameButtonBounds;
        }

        public Rectangle getNewGameButtonBounds() {
            return newGameButtonBounds;
        }
        public Rectangle getTutorialButtonBounds() {
            return tutorialButtonBounds;
        }
        public Rectangle getSettingsButtonBounds() {
            return settingsButtonBounds;
        }

        public void dispose() {
            backgroundTexture.dispose();
            joinGameButton.dispose();
            newGameButton.dispose();
            tutorialButton.dispose();
            settingsButton.dispose();
        }

    }
}
