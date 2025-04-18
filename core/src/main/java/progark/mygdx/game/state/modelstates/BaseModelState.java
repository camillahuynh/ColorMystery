package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.networking.FirebaseInterface;

public abstract class BaseModelState implements GameModelState {
    protected ModelStateManager modelStateManager;
    protected Game game;
    protected FirebaseInterface firebaseInterface;

    public BaseModelState(ModelStateManager modelStateManager, Game game, FirebaseInterface firebaseInterface) {
        this.modelStateManager = modelStateManager;
        this.game = game;
        this.firebaseInterface = firebaseInterface;
    }
    @Override public void exit() {}
}
