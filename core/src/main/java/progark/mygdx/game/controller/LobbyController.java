package progark.mygdx.game.controller;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.LobbyState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.view.LobbyView;
import progark.mygdx.game.view.SettingsView;

public class LobbyController {
    private LobbyState state;
    private LobbyView lobbyView;
    FirebaseInterface _FBIC;

    public LobbyController(LobbyState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.lobbyView = new LobbyView(state.getCamera());
    }

    public void handleInput() {

    }

    public void update(float dt) {
        handleInput();
    }
    public void render(SpriteBatch sb) {
        lobbyView.render(sb);
    }

    public void dispose() {
        lobbyView.dispose();
    }

    public void enter() {

    }

    public void exit() {
        dispose();
    }

}

