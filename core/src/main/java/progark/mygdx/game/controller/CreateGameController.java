package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.states.CreateGameState;
import progark.mygdx.game.view.CreateGameView;

class CreateGameController{

    private CreateGameState state;
    private CreateGameView createGameView;
    private FirebaseInterface _FBIC;
    public CreateGameController(CreateGameState state, FirebaseInterface _FBIC) {
        this.state = state;
        this.createGameView = new CreateGameView();
        this._FBIC = _FBIC;
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            createGameView.getCamera().unproject(touchPos);
        }
    }
}

