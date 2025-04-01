package progark.mygdx.game.controller;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.view.SettingsView;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.manager.MusicManager;
import progark.mygdx.game.view.SettingsView;

public class SettingsController {
    private SettingsState state;
    private SettingsView settingsView;
    FirebaseInterface _FBIC;

    public SettingsController(SettingsState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.settingsView = new SettingsView(state.getCamera());
    }

    public void update(float dt) {
        handleInput();
    }
    public void render(SpriteBatch sb) {
        settingsView.render(sb);
    }

    public void dispose() {
        settingsView.dispose();
    }

    public void enter() {

    }

    public void exit() {
        dispose();
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPosition);

            if (settingsView.getToggleMusicBounds().contains(touchPosition.x, touchPosition.y)) {
                MusicManager.getInstance().toggleMusic();
            }

            if (settingsView.getToggleColorBlindBounds().contains(touchPosition.x, touchPosition.y)) {
                System.out.print("Colorblind mode changed."); // placeholder for colorblind mode handling
            }

            if (settingsView.getCrossButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                System.out.println("Closing settings.."); // placeholder for state handling
                // state.getStateManager().returnToPreviousState();
            }
        }
    }
}
