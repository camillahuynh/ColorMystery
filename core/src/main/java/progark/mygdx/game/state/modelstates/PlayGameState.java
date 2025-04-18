package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class PlayGameState extends BaseModelState {
    private ModelStateManager manager;
    private Game game;
    private FirebaseInterface fbInterface;
    public PlayGameState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
        this.game = game;
        this.fbInterface = fbInterface;
        this.manager= manager;
    }

    @Override public void enter() {
        game.setStatus("in_progress");
        fbInterface.updateGameState(game.getPin(), "in_progress");
    }

    @Override
    public void update(float dt) {
        // Game logic, checking turns, guesses, etc.
        if (manager.getGame().isGameOver()) {
            manager.setState(new FinishedGameState(game, fbInterface, manager));
        }
    }
}
