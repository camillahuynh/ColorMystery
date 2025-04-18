package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;

import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.state.viewstates.JoinLobbyState;
import progark.mygdx.game.state.viewstates.SettingsViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.JoinLobbyView;

public class JoinLobbyController {
    private JoinLobbyState state;
    private JoinLobbyView joinLobbyView;
    private FirebaseInterface _FBIC;
    private Game game;
    private String pin;

    public JoinLobbyController(JoinLobbyState state, FirebaseInterface _FBIC, String pin) {
        this.state = state;
        this._FBIC = _FBIC;
        this.pin = pin;
        this.joinLobbyView = new JoinLobbyView(state.getCamera(), pin);
        listenForPlayers();
    }

    private void listenForPlayers(){
        _FBIC.listenForPlayers(pin, new FirebaseInterface.PlayerUpdateListener() {
            @Override
            public void onPlayersUpdated(List<String> playerNames) {
                Gdx.app.postRunnable(() -> {
                    joinLobbyView.updatePlayers(playerNames);
                });
            }

            @Override
            public void onError(String error) {

            }
        });
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (joinLobbyView.getBackButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinLobbyView.setBackButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinLobbyView.setBackButtonPressed(false);
                        state.getStateManager().returnToPreviousState();
                    }
                }, 0.5f);
            }

            if (joinLobbyView.getSettingsButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinLobbyView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinLobbyView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsViewState(state.getStateManager()));
                    }
                }, 0.5f);
            }

            if (joinLobbyView.getExitButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinLobbyView.setExitButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinLobbyView.setExitButtonPressed(false);
                        state.getStateManager().setState(new StartMenuViewState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
            }

        }
    }

    public void update(float dt) {
        handleInput();
    }
    public void render(SpriteBatch sb) {
        joinLobbyView.render(sb);
    }

    public void dispose() {
        joinLobbyView.dispose();
    }

    public void enter() {

    }

    public void exit() {
        dispose();
    }
}
