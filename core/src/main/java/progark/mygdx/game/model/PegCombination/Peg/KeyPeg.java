package progark.mygdx.game.model.PegCombination.Peg;

import java.util.List;

public class KeyPeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        new Color("white"),
        new Color("black"));

    private Color color;
    private String figure;

    public KeyPeg(String color) {
        setColor(color);
    }

    /**
     * @param color
     *
     *          check whether a certain color is allowed for keypeg
     */
    public boolean isAllowedColor(String color) {
        Color checkedColor = new Color(color);
        if (!ALLOWED_COLORS.contains(checkedColor)) {
            return false;
        }
        return true;
    }

    /**
     * @return color of this keypeg
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * @param color
     *
     *          setting the color of a keypeg and updating the figure
     */
    public void setColor(String color) {
        if (isAllowedColor(color)) {
            this.color = new Color(color);
            setFigure(this.color.getFigure());
        } else {
            throw new IllegalArgumentException("Invalid color as keypeg: " + color);
        }
    }

    /**
     * @return the figure of the keypeg
     */
    public String getFigure() {
        return figure;
    }

    /**
     * @param figure
     *
     *          setting the figure of this keypeg
     */
    private void setFigure(String figure) {
        this.figure = figure;
    }
}
