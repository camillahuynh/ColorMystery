package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.states.JoinGameState;
import progark.mygdx.game.states.LobbyState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.CreateGameView;
import progark.mygdx.game.view.StartMenuView;

public class StartMenuController{
    private boolean howToPlayIsClicked;
    private boolean goToGameIsClicked;
    private StartMenuView startMenuView;
    private StartMenuState state;
    private FirebaseInterface _FBIC;


    public StartMenuController(StartMenuState state, FirebaseInterface _FBIC) {
        this.state = state;
        this._FBIC = _FBIC;
        this.startMenuView = new StartMenuView(state.getCamera());
        Gdx.input.setInputProcessor(startMenuView.getStage());
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (startMenuView.getNewGameButtonBounds().contains(touchPos.x, touchPos.y)) {
                startMenuView.setNewGamePressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        startMenuView.setNewGamePressed(false);
                        state.getStateManager().setState(new CreateGameState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
            }

            if (startMenuView.getJoinGameButtonBounds().contains(touchPos.x,touchPos.y)){
                startMenuView.setJoinGamePressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        startMenuView.setJoinGamePressed(false);
                        state.getStateManager().setState(new JoinGameState(state.getStateManager(), _FBIC));
                    }
                }, 0.5f);
            }

        }
    }

    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        startMenuView.render(sb);
    }

    public void enter() {
    }

    public void dispose() {
        startMenuView.dispose();
    }

    public void exit() {
        dispose();
    }

}
