package progark.mygdx.game.networking;

import java.util.List;

import progark.mygdx.game.DataHolderClass;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;

public interface FirebaseInterface {
    public void createGame(String pin, Game game);
    public void joinLobby(String pin, Player player, Runnable onSuccess, Runnable onFail);
    public void SomeFunction();

    public void FirstFireBaseTest();

    public void SetOnValueChangedListener(DataHolderClass dataholder);

    public void SetValueInDb(String target, String value);

    public void listenForPlayers(String pin, PlayerUpdateListener listener);
    interface PlayerUpdateListener {
         void onPlayersUpdated(List<String> playerNames);

        void onError(String error);
    }
}
