package progark.mygdx.game.state.modelstates;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class PlayGameState extends BaseModelState {
    public PlayGameState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
    }

    @Override public void enter() {
        Gdx.app.log("MODEL_STATE", "Entering PlayGameState");
        game.setStatus("in_progress");
        firebaseInterface.updateGameState(game.getPin(), "in_progress");
    }

    @Override
    public void update(float dt) {
        // Game logic, checking turns, guesses, etc.
        if (modelStateManager.getGame().isGameOver()) {
            modelStateManager.setState(new FinishedGameState(game, firebaseInterface, modelStateManager));
        }
    }
}
