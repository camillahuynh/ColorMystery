package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;
import java.util.function.Consumer;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.JoinGameState;
import progark.mygdx.game.states.JoinLobbyState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.JoinGameView;

public class JoinGameController{
    private JoinGameView joinGameView;
    private JoinGameState state;
    private FirebaseInterface _FBIC;
    //private boolean fullLobby;

    public JoinGameController(JoinGameState state, FirebaseInterface _FBIC) {
        this.state = state;
        this._FBIC = _FBIC;
        this.joinGameView = new JoinGameView(state.getCamera());
        Gdx.input.setInputProcessor(joinGameView.getStage());
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (joinGameView.getBackButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinGameView.setBackButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinGameView.setBackButtonPressed(false);
                        state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }

            if (joinGameView.getSettingsButtonBounds().contains(touchPos.x,touchPos.y)){
                joinGameView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinGameView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }

            if (joinGameView.getJoinGameBounds().contains(touchPos.x, touchPos.y)){
                if (joinGameView.isNicknameEntered() && joinGameView.isPinEntered()){
                    joinGameView.setJoinButtonPressed(true);
                    Timer.schedule(new Timer.Task() {
                        @Override
                        public void run() {
                            joinGameView.setJoinButtonPressed(false);
                        }
                    }, 0.2f);

                    String nickname = joinGameView.getNickname();
                    String pin = joinGameView.getPin();
                    Player player = new Player();
                    player.setName(nickname);

                    checkPlayerCount(pin, (isFull) -> {
                        if (isFull) {
                            Gdx.app.postRunnable(() -> joinGameView.setErrorMessage("Game is full"));
                        } else {
                            _FBIC.joinLobby(pin, player, () -> {
                                Gdx.app.postRunnable(() ->
                                    state.getStateManager().setState(new JoinLobbyState(state.getStateManager(), _FBIC, pin))
                                );
                            }, () -> {
                                Gdx.app.postRunnable(() -> joinGameView.setErrorMessage("Failed to join lobby or lobby does not exist"));
                            });
                        }
                    });
                }
            }
        }
    }

    public void checkPlayerCount(String pin, java.util.function.Consumer<Boolean> callback) {
        _FBIC.listenForPlayers(pin, new FirebaseInterface.PlayerUpdateListener() {
            @Override
            public void onPlayersUpdated(List<String> playerNames) {
                boolean isFull = playerNames.size() >= 6;
                callback.accept(isFull);
            }

            @Override
            public void onError(String error) {
                Gdx.app.log("FIREBASE", "Error while checking player count: " + error);
                callback.accept(false); // or true if you want to block on error
            }
        });
    }


    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        joinGameView.render(sb);
    }

    public void enter() {
    }

    public void dispose() {
        joinGameView.dispose();
    }

    public void exit() {
        dispose();
    }

}

