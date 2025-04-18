package progark.mygdx.game.manager;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.state.modelstates.GameModelState;
import progark.mygdx.game.state.modelstates.WaitingState;

public class ModelStateManager {
    private Game game;
    private GameModelState currentState;

    public ModelStateManager(Game game) {
        this.game = game;
        this.currentState = new WaitingState(this);
        currentState.enter();
    }

    public void update(float dt) {
        currentState.update(dt);
    }

    public void setState(GameModelState newState) {
        currentState.exit();
        currentState = newState;
        currentState.enter();
    }

    public Game getGame() {
        return game;
    }

    public int getRequiredPlayerCount() {
        return 2; // or however many you want
    }
}
