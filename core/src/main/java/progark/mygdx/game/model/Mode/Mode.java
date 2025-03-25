package progark.mygdx.game.model.Mode;

public abstract class Mode{
    protected final int numColors;
    protected final int numPegs;
    protected final String mode;
    private boolean isColorBlind;

    public Mode(String mode, int numColors, int numPegs, boolean isColorBlind){
        this.mode = mode;
        this.numColors = numColors;
        this.numPegs = numPegs;
        this.isColorBlind = isColorBlind;
    }

    /**
     * @param isColorBlind
     * set the game's mode as color blind mode
     */
    public void setIsColorBlind(boolean isColorBlind) {
        this.isColorBlind = isColorBlind;
    }

    /**
     * @return whether the mode is color blind or not
     */
    public boolean getIsColorBlind() {
        return isColorBlind;
    }

    /**
     * @return the mode as a string
     */
    public String getMode() {
        return mode;
    }

    /**
     * @return the number of pegs in this mode
     */
    public int getNumPegs() {
        return numPegs;
    }

    /**
     * @return the number of colors available for this mode
     */
    public int getNumColors() {
        return numColors;
    }




}
