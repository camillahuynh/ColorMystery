package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.manager.ModelStateManager;

public abstract class BaseModelState implements GameModelState {
    protected Game game;
    protected ModelStateManager modelStateManager;

    public BaseModelState(Game game, ModelStateManager modelStateManager) {
        this.game = game;
        this.modelStateManager = modelStateManager;
    }

    // Called when entering this state (e.g., setup the game or transition state)
    public abstract void enterState();

    // Called every frame to update the state logic (e.g., check for win condition)
    public abstract void updateState(float delta);

    // Called when exiting this state (e.g., clean up or transition to another state)
    public abstract void exitState();

    // Optional: Common utility to check if the game has ended
    protected boolean isGameOver() {
        return game.getState().equals("GAME_OVER");
    }
}
