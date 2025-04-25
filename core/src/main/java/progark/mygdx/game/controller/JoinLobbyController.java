package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.state.viewstates.GamePlayViewState;
import progark.mygdx.game.state.viewstates.JoinLobbyState;
import progark.mygdx.game.state.viewstates.SettingsViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.JoinLobbyView;

public class JoinLobbyController {
    private JoinLobbyState state;
    private JoinLobbyView joinLobbyView;
    private GameContext context;
    private String pin;

    public JoinLobbyController(JoinLobbyState state, GameContext context, String pin) {
        this.state = state;
        this.context = context;
        this.pin = pin;
        this.joinLobbyView = new JoinLobbyView(state.getCamera(), pin);
        listenForPlayers();
        fetchGame();
        listenForGameStart();
    }

    private void fetchGame(){
        context.getFirebaseInterface().getGame(pin, game -> {
            Gdx.app.postRunnable(() -> {
                if (game != null) {
                    context.setGame(game);
                    System.out.println("Game from joinlobbycontroller:" + game);
                }
            });
        }, () -> {
            Gdx.app.postRunnable(() -> {
                System.err.println("Failed joinlobbycontroller ");
            });
        });
    }

    private void listenForPlayers(){
        context.getFirebaseInterface().listenForPlayers(pin, new FirebaseInterface.PlayerUpdateListener() {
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

    public void listenForGameStart(){
        context.getFirebaseInterface().listenForStatusChange(pin, new FirebaseInterface.UpdateGameStatusListener() {

            @Override
            public void onStatusChanged() {
                Gdx.app.postRunnable(() -> {
                    ModelStateManager modelStateManager = new ModelStateManager(context);
                    context.setModelStateManager(modelStateManager);
                    context.getModelStateManager().update();
                    context.getViewStateManager().setState(new GamePlayViewState(context));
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

            if (joinLobbyView.getSettingsButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinLobbyView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinLobbyView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsViewState(context));
                    }
                }, 0.5f);
            }

            if (joinLobbyView.getExitButtonBounds().contains(touchPos.x, touchPos.y)) {
                joinLobbyView.setExitButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinLobbyView.setExitButtonPressed(false);
                        state.getStateManager().setState(new StartMenuViewState(context));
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
