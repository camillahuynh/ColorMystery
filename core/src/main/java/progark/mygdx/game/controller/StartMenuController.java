package progark.mygdx.game.controller;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.StartMenuView;

public class StartMenuController{
    private StartMenuState state;
    private StartMenuView startMenuView;
    FirebaseInterface _FBIC;
    private boolean howToPlayIsClicked;
    private boolean goToGameIsClicked;

    public StartMenuController(StartMenuState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.startMenuView= new StartMenuView(state.getCamera());
        this._FBIC = _FBIC;
    }

    public void handleInput() {

    }

    public void update(float dt) {
        handleInput();
    }

    public void render(SpriteBatch sb) {
        startMenuView.render(sb);
    }

    public void dispose() {
        startMenuView.dispose();
    }

    public void enter() {
    }

    public void exit() {
        dispose();
    }



}
