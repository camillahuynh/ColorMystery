package progark.mygdx.game;

public interface FirebaseInterface {
    public void createGame(String nickname, String pin, String mode, String level, String player);
    public void SomeFunction();

    public void FirstFireBaseTest();

    public void SetOnValueChangedListener(DataHolderClass dataholder);

    public void SetValueInDb(String target, String value);
}
