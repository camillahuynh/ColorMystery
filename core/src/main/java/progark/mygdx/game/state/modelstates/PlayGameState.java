package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;

public class PlayGameState extends BaseModelState {
    public PlayGameState(ModelStateManager manager) {
        super(manager);
    }

    @Override
    public void update(float dt) {
        // Game logic, checking turns, guesses, etc.
        if (manager.getGame().isGameOver()) {
            manager.setState(new FinishedState(manager));
        }
    }
}
