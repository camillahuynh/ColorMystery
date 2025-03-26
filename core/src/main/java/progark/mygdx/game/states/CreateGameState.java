package progark.mygdx.game.states;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.CreateGameController;

public class CreateGameState {
    private CreateGameController controller;
    private FirebaseInterface _FBIC;
    public CreateGameState(GameStateManager stateManager, FirebaseInterface _FBIC) {
        super(stateManager);
        this.controller = new CreateGameController(this, _FBIC);

    }
}
