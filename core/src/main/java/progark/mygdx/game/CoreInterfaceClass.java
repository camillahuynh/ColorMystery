package progark.mygdx.game;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;

public class CoreInterfaceClass implements FirebaseInterface {

    @Override
    public void createGame(String pin, Game game) {

    }

    @Override
    public void joinLobby(String pin, Player player, Runnable onSuccess, Runnable onFail) {

    }

    @Override
    public void SomeFunction() {
        System.out.println("Wubbbadubbbbba");
    }

    @Override
    public void FirstFireBaseTest() {

    }

    @Override
    public void SetOnValueChangedListener(DataHolderClass dataholder) {

    }

    /*
    @Override
    public void SetOnValueChangedListener() {

    }
*/
    @Override
    public void SetValueInDb(String target, String value) {

    }

    @Override
    public void listenForPlayers(String pin, PlayerUpdateListener listener) {

    }
}
