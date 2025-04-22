package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.state.viewstates.JoinGameViewState;
import progark.mygdx.game.state.viewstates.JoinLobbyState;
import progark.mygdx.game.state.viewstates.SettingsViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.JoinGameView;

public class JoinGameController{
    private JoinGameView joinGameView;
    private JoinGameViewState state;
    private GameContext context;

    public JoinGameController(JoinGameViewState state, GameContext context) {
        this.state = state;
        this.context = context;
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
                        state.getStateManager().setState(new StartMenuViewState(context));
                    }
                }, 0.2f);
            }

            if (joinGameView.getSettingsButtonBounds().contains(touchPos.x,touchPos.y)){
                joinGameView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinGameView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsViewState(context));
                    }
                }, 0.2f);
            }

            if (joinGameView.getJoinGameBounds().contains(touchPos.x, touchPos.y)){
                String nickname = joinGameView.getNickname().trim();
                if (nickname.isEmpty()) {
                    Gdx.app.log("CREATE_GAME", "Nickname is required to start the game.");
                    joinGameView.triggerNicknameWarning();
                    return;
                }
                if (joinGameView.isNicknameEntered() && joinGameView.isPinEntered()){
                    joinGameView.setJoinButtonPressed(true);
                    Timer.schedule(new Timer.Task() {
                        @Override
                        public void run() {
                            joinGameView.setJoinButtonPressed(false);
                        }
                    }, 0.2f);
                    String pin = joinGameView.getPin();
                    Player player = new Player();
                    player.setName(nickname);
                    player.setIsColorblind(context.getColorBlindManager().isColorBlindOn());

                    checkPlayerCount(pin, (isFull) -> {
                        if (isFull) {
                            Gdx.app.postRunnable(() -> joinGameView.setErrorMessage("Game is full"));
                        } else {
                            context.getFirebaseInterface().joinLobby(pin, player, () -> {
                                Gdx.app.postRunnable(() ->
                                    state.getStateManager().setState(new JoinLobbyState(context, pin))
                                );
                            }, () -> {
                                Gdx.app.postRunnable(() -> joinGameView.setErrorMessage("Lobby does not exist"));
                            });
                        }
                    });
                }
            }
        }
    }

    public void checkPlayerCount(String pin, java.util.function.Consumer<Boolean> callback) {
        context.getFirebaseInterface().listenForPlayers(pin, new FirebaseInterface.PlayerUpdateListener() {
            @Override
            public void onPlayersUpdated(List<String> playerNames) {
                boolean isFull = playerNames.size() >= 6;
                callback.accept(isFull);
            }

            @Override
            public void onError(String error) {
                Gdx.app.log("FIREBASE", "Error while checking player count: " + error);
                callback.accept(false);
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

