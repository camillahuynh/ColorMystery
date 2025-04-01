package progark.mygdx.game.states;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface GameState {
    void enter();
    void handleInput();
    void update(float dt);
    void render(SpriteBatch sb);
    void exit();
    void dispose();
    void resize(int width, int height);
}
