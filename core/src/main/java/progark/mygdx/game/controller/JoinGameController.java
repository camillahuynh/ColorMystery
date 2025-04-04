package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.states.JoinGameState;
import progark.mygdx.game.states.JoinLobbyState;
import progark.mygdx.game.states.LobbyState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.CreateGameView;
import progark.mygdx.game.view.JoinGameView;
import progark.mygdx.game.view.StartMenuView;

public class JoinGameController{
    private JoinGameView joinGameView;
    private JoinGameState state;
    private FirebaseInterface _FBIC;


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
                            //state.getStateManager().setState(new LobbyState(state.getStateManager(), _FBIC));
                        }
                    }, 0.2f);
                    String nickname = joinGameView.getNickname();
                    String pin = joinGameView.getPin();
                    Player player = new Player();
                    player.setName(nickname);
                    _FBIC.joinLobby(pin, player, () -> {
                        // Navigate to WaitForHostState if joining lobby was successful
                        Gdx.app.postRunnable(() -> state.getStateManager().setState(new JoinLobbyState(state.getStateManager(), _FBIC, pin)));
                    }, () -> {
                        // Stay on JoinGameState and display an error message if joining lobby failed
                        //Gdx.app.postRunnable(() -> joinGameView.setErrorMessage("Lobby does not exist"));
                        //legg til error message dersom pin/game ikke finnes.
                    });


                }
            }
        }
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

