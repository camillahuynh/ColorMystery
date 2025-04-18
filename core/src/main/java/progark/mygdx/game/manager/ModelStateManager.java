package progark.mygdx.game.manager;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.state.modelstates.GameModelState;
import progark.mygdx.game.state.modelstates.WaitingState;

public class ModelStateManager {
    private Game game;
    private GameModelState currentState;
    private FirebaseInterface firebaseInterface;

    public ModelStateManager(Game game, FirebaseInterface firebaseInterface) {
        this.game = game;
        this.firebaseInterface = firebaseInterface;
        this.currentState = new WaitingState(game, firebaseInterface, this);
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

    public FirebaseInterface getFirebaseInterface() {
        return firebaseInterface;
    }


    public int getRequiredPlayerCount() {
        return 2; // or however many you want
    }
}
