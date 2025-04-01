package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Timer;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.CreateGameView;

public class CreateGameController {
    private CreateGameState state;
    private CreateGameView createGameView;
    private FirebaseInterface _FBIC;

    public CreateGameController(CreateGameState state, FirebaseInterface _FBIC) {
        this.state = state;
        this._FBIC = _FBIC;
        this.createGameView = new CreateGameView(state.getCamera());
        Gdx.input.setInputProcessor(createGameView.getStage());
    }


    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (createGameView.getBackBtnBound().contains(touchPos.x,touchPos.y)){
                createGameView.setBackButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }

            if (createGameView.getSettingsBtn().contains(touchPos.x,touchPos.y)){
                createGameView.setSettingsButtonPressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        state.getStateManager().setState(new SettingsState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }

            if (createGameView.getTimeBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedMode("time");
            }
            if (createGameView.getClassicBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedMode("classic");
            }
            if (createGameView.getEasyBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedLevel("easy");
            }
            if (createGameView.getMediumBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedLevel("medium");
            }
            if (createGameView.getHardBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedLevel("hard");
            }
            if (createGameView.getSingleBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedPlayer("single");
            }
            if (createGameView.getMultiBtnBound().contains(touchPos.x, touchPos.y)) {
                createGameView.setSelectedPlayer("multi");
            }

            if (createGameView.getCreateBtnBound().contains(touchPos.x,touchPos.y)){
                createGameView.setCreateGamePressed(true);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run() {
                        //state.getStateManager().setState(new GamePlayState(state.getStateManager(), _FBIC));
                    }
                }, 0.2f);
            }
        }
    }

    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        createGameView.render(sb);
    }

    public void enter() {
    }

    public void dispose() {
        createGameView.dispose();
    }

    public void exit() {
        dispose();
    }
}
