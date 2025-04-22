package progark.mygdx.game.manager;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

import progark.mygdx.game.GameContext;

public class ColorBlindManager {
    private boolean isColorBlindOn;

    public ColorBlindManager() {
        isColorBlindOn = false;
    }
    public boolean isColorBlindOn(){
        return isColorBlindOn;
    }

    public void setColorBlindOn(boolean isColorBlindOn){
        this.isColorBlindOn = isColorBlindOn;
        System.out.println("set Colorblind to : " + isColorBlindOn);
    }
}
