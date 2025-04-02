package progark.mygdx.game;

import java.util.List;

import progark.mygdx.game.model.Game;

public interface FirebaseInterface {
    public void createGame(String pin, Game game);
    public void SomeFunction();

    public void FirstFireBaseTest();

    public void SetOnValueChangedListener(DataHolderClass dataholder);

    public void SetValueInDb(String target, String value);

    public void listenForPlayers(String pin, PlayerUpdateListener listener);
    interface PlayerUpdateListener {
         void onPlayersUpdated(List<String> playerNames);
    }
}
