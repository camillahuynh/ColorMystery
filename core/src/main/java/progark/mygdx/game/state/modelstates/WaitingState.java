package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class WaitingState extends BaseModelState{
    private ModelStateManager manager;
    private Game game;
    private FirebaseInterface fbInterface;
    public WaitingState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
        this.game = game;
        this.fbInterface = fbInterface;
        this.manager = manager;
    }

    @Override public void enter() {
        game.setStatus("waiting");
        fbInterface.updateGameState(game.getPin(), "waiting");
    }

    @Override
    public void update(float dt) {
        if (manager.getGame().getPlayers().size() >= manager.getRequiredPlayerCount()) {
            manager.setState(new PlayGameState(game,fbInterface,manager));
        }
    }
}
