package progark.mygdx.game.state.viewstates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import progark.mygdx.game.GameContext;
import progark.mygdx.game.controller.SingleplayerLeaderboardController;
import progark.mygdx.game.main;
import progark.mygdx.game.manager.ViewStateManager;

public class SingleplayerLeaderboardViewState extends BaseViewState {
    private SingleplayerLeaderboardController controller;

    public SingleplayerLeaderboardViewState(GameContext context) {
        super(context);
        this.controller = new SingleplayerLeaderboardController(this, context);
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
    }


    @Override
    public void enter() {
        System.out.println("Entered SingleplayerLeaderboardViewState");
        controller.loadScores();
    }

    @Override
    public void handleInput() {
    }

    @Override
    public void update(float dt) {
        controller.update(dt);
        camera.update();
    }

    @Override
    public void render(SpriteBatch sb) {
        controller.update(Gdx.graphics.getDeltaTime());
        controller.render(sb);
    }

    @Override
    public void exit() {
    }

    @Override
    public void dispose() {
        controller.dispose();
    }

    public ViewStateManager getStateManager() {
        return context.getViewStateManager();
    }
}
