package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.manager.ModelStateManager;

public abstract class BaseModelState implements GameModelState {
    protected ModelStateManager modelStateManager;

    public BaseModelState(ModelStateManager modelStateManager) {
        this.modelStateManager = modelStateManager;
    }

    @Override public void enter() {}
    @Override public void exit() {}
}
