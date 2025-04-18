package progark.mygdx.game.state.modelstates;


import progark.mygdx.game.manager.ModelStateManager;

public class FinishedState extends BaseModelState {
    public FinishedState(ModelStateManager manager) {
        super(manager);
    }

    @Override
    public void update(float dt) {
        // Maybe update scores, show winners, etc.
    }
}
