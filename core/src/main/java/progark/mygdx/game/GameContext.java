package progark.mygdx.game;

import progark.mygdx.game.manager.ColorBlindManager;
import progark.mygdx.game.manager.ModelStateManager;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;
import progark.mygdx.game.networking.FirebaseInterface;
import progark.mygdx.game.manager.ViewStateManager;

public class GameContext {
    private FirebaseInterface firebaseInterface;
    private ViewStateManager viewStateManager;
    private Game game;
    private ModelStateManager modelStateManager;
    private ColorBlindManager colorBlindManager;
    private Player player;

    public GameContext(FirebaseInterface firebaseInterface, ViewStateManager viewStateManager, ColorBlindManager colorBlindManager, Game game) {
        this.firebaseInterface = firebaseInterface;
        this.viewStateManager = viewStateManager;
        this.colorBlindManager = colorBlindManager;
        this.game = game;

        if (game != null) {
            this.modelStateManager = new ModelStateManager(this);
        }
    }

    public void setGame(Game game) {
        this.game = game;
        this.modelStateManager = new ModelStateManager(this);
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return this.player;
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
    public void setModelStateManager(ModelStateManager modelStateManager){ this.modelStateManager = modelStateManager;}
    public ColorBlindManager getColorBlindManager() {return colorBlindManager; }
}
