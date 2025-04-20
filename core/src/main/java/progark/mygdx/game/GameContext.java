package progark.mygdx.game;

import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.manager.ViewStateManager;

public class GameContext {
    private FirebaseInterface firebaseInterface;
    private ViewStateManager viewStateManager;
    private Game game;
    private ModelStateManager modelStateManager;

    public GameContext(FirebaseInterface firebaseInterface, ViewStateManager viewStateManager, Game game) {
        this.firebaseInterface = firebaseInterface;
        this.viewStateManager = viewStateManager;
        this.game = game;

        if (game != null) {
            this.modelStateManager = new ModelStateManager(game, firebaseInterface);
        }
    }

    public void setGame(Game game) {
        this.game = game;
        this.modelStateManager = new ModelStateManager(game, firebaseInterface);
    }

    public FirebaseInterface getFirebaseInterface() {
        return firebaseInterface;
    }

    public ViewStateManager getViewStateManager() {
        return viewStateManager;
    }

    public Game getGame() {
        return game;
    }

    public ModelStateManager getModelStateManager() {
        return modelStateManager;
    }
}
