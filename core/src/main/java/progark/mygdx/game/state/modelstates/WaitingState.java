package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;

public class WaitingState extends BaseModelState{
    public WaitingState(ModelStateManager manager) {
        super(manager);
    }

    @Override
    public void update(float dt) {
        if (manager.getGame().getPlayers().size() >= manager.getRequiredPlayerCount()) {
            manager.setState(new PlayGameState(manager));
        }
    }
}
