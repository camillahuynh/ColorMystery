package progark.mygdx.game.state.modelstates;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;

public class FinishedGameState extends BaseModelState{
    private ModelStateManager manager;
    private Game game;
    private FirebaseInterface fbInterface;
    public FinishedGameState(Game game, FirebaseInterface fbInterface, ModelStateManager manager) {
        super(manager, game, fbInterface);
        this.game = game;
        this.fbInterface = fbInterface;
        this.manager= manager;
    }

    @Override public void enter() {
        game.setStatus("finished");
        fbInterface.updateGameState(game.getPin(), "finished");
    }

    @Override
    public void update(float dt) {
        // Maybe update scores, show winners, etc.
    }
}
