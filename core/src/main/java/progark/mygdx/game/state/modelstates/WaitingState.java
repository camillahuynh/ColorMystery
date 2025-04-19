package progark.mygdx.game.state.modelstates;

import com.badlogic.gdx.Gdx;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class WaitingState extends BaseModelState{
    public WaitingState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
    }

    @Override public void enter() {
        Gdx.app.log("MODEL_STATE", "Entering WaitingState");
        game.setStatus("waiting");
        firebaseInterface.updateGameState(game.getPin(), "waiting");
    }

    @Override
    public void update(float dt) {
        modelStateManager.setState(new PlayGameState(game,firebaseInterface,modelStateManager));

    }
}
