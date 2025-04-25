package progark.mygdx.game.state.modelstates;

public interface GameModelState {
    void enter();         // When entering the state
    void update(); // Game loop update
    void exit();          // When leaving the state

}
