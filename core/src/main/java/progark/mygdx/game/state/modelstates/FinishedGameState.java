package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;

public class FinishedGameState extends BaseModelState{
    private ModelStateManager manager;
    public FinishedGameState(ModelStateManager manager) {
        super(manager);
        this.manager = manager;
    }

    @Override
    public void update(float dt) {
        // Maybe update scores, show winners, etc.
    }
}
