package progark.mygdx.game;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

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

    void saveScore(Player player, Runnable onSuccess, Runnable onFail);

    void getSingleplayerScores(Consumer<List<Player>> onSuccess, Runnable onFail);

    void getPlayerAndScore(String pin, Consumer<Map<String, Integer>> onSuccess, Runnable onFail);

    void clearAllScores(Runnable onSuccess, Runnable onFail);

    interface PlayerUpdateListener {
         void onPlayersUpdated(List<String> playerNames);

        void onError(String error);
    }
}
