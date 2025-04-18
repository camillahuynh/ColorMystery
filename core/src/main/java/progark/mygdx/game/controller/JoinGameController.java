package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import java.util.List;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.state.viewstates.JoinGameViewState;
import progark.mygdx.game.state.viewstates.SettingsViewState;
import progark.mygdx.game.state.viewstates.StartMenuViewState;
import progark.mygdx.game.view.JoinGameView;

public class JoinGameController{
    private JoinGameView joinGameView;
    private JoinGameViewState state;
    private FirebaseInterface _FBIC;

    public JoinGameController(JoinGameViewState state, FirebaseInterface _FBIC) {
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
                        state.getStateManager().setState(new StartMenuViewState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }

            if (joinGameView.getSettingsButtonBounds().contains(touchPos.x,touchPos.y)){
                joinGameView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        joinGameView.setSettingsButtonPressed(false);
                        state.getStateManager().setState(new SettingsViewState(state.getStateManager(), _FBIC));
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

