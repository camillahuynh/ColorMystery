package progark.mygdx.game.controller;


import progark.mygdx.game.GameContext;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.state.modelstates.WaitingState;
import progark.mygdx.game.state.viewstates.GamePlayViewState;
import progark.mygdx.game.state.viewstates.GameViewState;
import progark.mygdx.game.state.viewstates.LobbyViewState;
import progark.mygdx.game.view.GameView;
import progark.mygdx.game.view.LobbyView;

public class GameController {
    private GamePlayViewState state;
    private GameView gameView;
    private GameContext context;

    public GameController(GamePlayViewState state, GameContext context) {
        this.context = context;
        this.state = state;
        this.gameView = new GameView(state.getCamera(), context.getGame());
    }

    public void update(float deltaTime) {
        context.getModelStateManager().update(deltaTime);
    }
}

