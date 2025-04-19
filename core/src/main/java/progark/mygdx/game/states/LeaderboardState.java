package progark.mygdx.game.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import javax.swing.plaf.nimbus.State;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.LeaderBoardController;
import progark.mygdx.game.controller.LocalLeaderBoardController;
import progark.mygdx.game.main;

public class LeaderboardState extends BaseState {
    private LocalLeaderBoardController controller;
    private FirebaseInterface _FBIC;
    private String pin;
    private String nickname;

    public LeaderboardState(StateManager stateManager, FirebaseInterface _FBIC, String pin, String nickname) {
        super(stateManager);
        this._FBIC = _FBIC;
        this.pin = pin;
        this.nickname = nickname;
        this.controller = new LocalLeaderBoardController(this, _FBIC, pin, nickname);
        camera.setToOrtho(false, main.WIDTH, main.HEIGHT);
    }


    @Override
    public void enter() {
        System.out.println("Entered LeaderboardState");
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

    public StateManager getStateManager() {
        return stateManager;
    }
}
