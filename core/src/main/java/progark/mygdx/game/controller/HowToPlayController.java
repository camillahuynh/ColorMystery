package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.HowToPlayState;
import progark.mygdx.game.states.SettingsState;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.HowToPlayView;

public class HowToPlayController {
    private HowToPlayState state;
    private HowToPlayView howToPlayView;
    FirebaseInterface _FBIC;

    public HowToPlayController(HowToPlayState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.howToPlayView = new HowToPlayView(state.getCamera());
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            state.getCamera().unproject(touchPos);

            if (howToPlayView.getBackButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().returnToPreviousState();
            }

            if (howToPlayView.getSettingsButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().setState(new SettingsState(state.getStateManager(), _FBIC));
            }

            if (howToPlayView.getExitButtonBounds().contains(touchPos.x, touchPos.y)) {
                state.getStateManager().setState(new StartMenuState(state.getStateManager(), _FBIC));
            }
        }
    }

    public void update(float dt) {
        handleInput();
    }
    public void render(SpriteBatch sb) {
        howToPlayView.render(sb);
    }

    public void dispose() {
        howToPlayView.dispose();
    }

    public void enter() {

    }

    public void exit() {
        dispose();
    }

}

