package progark.mygdx.game.controller;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.view.SettingsView;

public class SettingsController {
    private SettingsState state;
    private SettingsView settingsView;
    FirebaseInterface _FBIC;

    public SettingsController(SettingsState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.settingsView = new SettingsView(state.getCamera());
    }

    public void handleInput() {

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

}
