package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;

public class PlayGameState extends BaseModelState {
    private ModelStateManager manager;
    public PlayGameState(ModelStateManager manager) {
        super(manager);
        this.manager = manager;
    }

    @Override
    public void update(float dt) {
        // Game logic, checking turns, guesses, etc.
        if (manager.getGame().isGameOver()) {
            manager.setState(new FinishedGameState(manager));
        }
    }
}
