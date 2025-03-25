package progark.mygdx.game.model;

import progark.mygdx.game.model.Mode.Mode;

public class CodeGenerator {
    private Game game;

    public CodeGenerator(Game game){
        this.game = game;
    }

    public Mode getMode(){
        return this.game.getMode();
    }



}
