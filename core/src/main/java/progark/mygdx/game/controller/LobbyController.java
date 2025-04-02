package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.states.LobbyState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.CreateGameView;
import progark.mygdx.game.view.LobbyView;
import progark.mygdx.game.view.SettingsView;

public class LobbyController {
    private LobbyState state;
    private LobbyView lobbyView;

    FirebaseInterface _FBIC;

    public LobbyController(LobbyState state, FirebaseInterface _FBIC, Game game) {
        this.state = state;
        this._FBIC = _FBIC;
        this.lobbyView = new LobbyView(state.getCamera());
        _FBIC.createGame(game.getPin(), game);
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (lobbyView.getBackButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().returnToPreviousState();
            }

            if (lobbyView.getSettingsButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().setState(new SettingsState(state.getStateManager(), _FBIC));
            }

            if (lobbyView.getExitButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
            }
        }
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

