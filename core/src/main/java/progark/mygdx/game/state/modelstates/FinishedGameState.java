package progark.mygdx.game.state.modelstates;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class FinishedGameState extends BaseModelState{
    public FinishedGameState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
    }

    @Override public void enter() {
        Gdx.app.log("MODEL_STATE", "Entering FinishedGameState");
        game.setStatus("finished");
        firebaseInterface.updateGameState(game.getPin(), "finished");
    }

    @Override
    public void update(float dt) {
        // Maybe update scores, show winners, etc.
    }
}
