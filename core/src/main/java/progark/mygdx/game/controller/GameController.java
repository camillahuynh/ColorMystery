package progark.mygdx.game.controller;


import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.state.modelstates.WaitingState;
import progark.mygdx.game.state.viewstates.GameViewState;

public class GameController {
    private ModelStateManager modelStateManager;
    private Game game;

    public GameController(Game game, FirebaseInterface fbInterface) {
        this.game = game;
        this.modelStateManager = new ModelStateManager(game, fbInterface);
        this.modelStateManager.setState(new WaitingState(game, fbInterface, modelStateManager));
    }

    public void update(float deltaTime) {
        modelStateManager.update(deltaTime);
    }
}

