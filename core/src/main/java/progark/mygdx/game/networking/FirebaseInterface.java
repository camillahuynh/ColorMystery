package progark.mygdx.game.networking;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import progark.mygdx.game.DataHolderClass;
import progark.mygdx.game.GameContext;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;

public interface FirebaseInterface {
    public void createGame(String pin, Game game);
    public void joinLobby(String pin, Player player, Runnable onSuccess, Runnable onFail);

    public void SetOnValueChangedListener(DataHolderClass dataholder);

    public void SetValueInDb(String target, String value);
    public void updateGameState(String pin, String status);

    public void listenForPlayers(String pin, PlayerUpdateListener listener);
    void listenForStatusChange(String pin, UpdateGameStatusListener listener);

    void saveScore(GameContext context, Player player, Runnable onSuccess, Runnable onFail);

    void getAllScores(Consumer<Map<String, Integer>> onSuccess, Runnable onFail);

    void getScoresByPin(String pin, Consumer<Map<String, Integer>> onSuccess, Runnable onFail);

    void clearAllScores(Runnable onSuccess, Runnable onFail);
    void getGame(String pin, Consumer<Map<String, Integer>> onSuccess, Runnable onFail);

    interface PlayerUpdateListener {
        void onPlayersUpdated(List<String> playerNames);
        void onError(String error);
    }

    interface UpdateGameStatusListener {
        void onStatusChanged();
        void onError(String error);
    }

}
