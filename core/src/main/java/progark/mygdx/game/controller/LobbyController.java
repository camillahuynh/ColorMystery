package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.states.LobbyState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.CreateGameView;
import progark.mygdx.game.view.LobbyView;

public class LobbyController {
    private LobbyState state;
    private LobbyView lobbyView;
    private Game game;

    FirebaseInterface _FBIC;

    public LobbyController(LobbyState state, FirebaseInterface _FBIC, Game game) {
        this.state = state;
        this._FBIC = _FBIC;
        this.game = game;
        this.lobbyView = new LobbyView(state.getCamera(), game);
        _FBIC.createGame(game.getPin(), game);
        listenForPlayers();
    }

    private void listenForPlayers(){
        _FBIC.listenForPlayers(game.getPin(), new FirebaseInterface.PlayerUpdateListener() {
            @Override
            public void onPlayersUpdated(List<String> playerNames) {
                Gdx.app.postRunnable(() -> {
                    lobbyView.updatePlayers(playerNames);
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

            if (lobbyView.getBackButtonBounds().contains(touchPos.x, touchPos.y)) {
                lobbyView.setBackButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        lobbyView.setBackButtonPressed(false);
                        state.getStateManager().returnToPreviousState();
                    }
                }, 0.5f);
            }

            if (lobbyView.getSettingsButtonBounds().contains(touchPos.x, touchPos.y)) {
                lobbyView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        lobbyView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
            }

            if (lobbyView.getExitButtonBounds().contains(touchPos.x, touchPos.y)) {
                lobbyView.setExitButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        lobbyView.setExitButtonPressed(false);
                        state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
            }

            if (lobbyView.getStartGameButtonBounds().contains(touchPos.x, touchPos.y)) {
                lobbyView.setStartGameButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        lobbyView.setStartGameButtonPressed(false);
                        //state.getStateManager().setState(new GamePlayState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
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

