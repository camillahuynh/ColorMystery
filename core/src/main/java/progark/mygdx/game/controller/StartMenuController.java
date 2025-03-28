package progark.mygdx.game.controller;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.StartMenuState;
import progark.mygdx.game.view.StartMenuView;

public class StartMenuController{
    private StartMenuState state;
    private StartMenuView startMenuView;
    private boolean howToPlayIsClicked;
    private boolean goToGameIsClicked;

    public StartMenuController(StartMenuState state, FirebaseInterface _FBIC) {
        this.state = state;
        //this.startMenuView= new StartMenuView(state.getCamera());
    }

}
