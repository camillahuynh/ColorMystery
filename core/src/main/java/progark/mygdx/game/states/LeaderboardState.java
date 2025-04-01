package progark.mygdx.game.states;

import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.controller.LeaderBoardController;
import progark.mygdx.game.controller.LocalLeaderBoardController;

public class LeaderboardState extends BaseState {
    private LocalLeaderBoardController controller;
    private FirebaseInterface _FBIC;

    public LeaderboardState(StateManager stateManager, FirebaseInterface _FBIC) {
        //super(stateManager);
        this._FBIC = _FBIC;
        this.controller = new LocalLeaderBoardController(this, _FBIC);
    }



}
