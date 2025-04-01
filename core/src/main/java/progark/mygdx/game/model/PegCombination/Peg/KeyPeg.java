package progark.mygdx.game.model.PegCombination.Peg;

import java.util.List;
import java.util.Objects;

public class KeyPeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        Color.of("white"),
        Color.of("black"));

    private Color color;
    private String figure;

    public KeyPeg(String color) {
        setColor(color);
    }

    /**
     * @param color
     * @return whether the input is a valid color for key pegs
     */
    public boolean isAllowedColor(String color) {
        try {
            return ALLOWED_COLORS.contains(Color.of(color));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * @return the color of this key peg
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * @param color
     * sets the color of this key peg as the input
     */
    public void setColor(String color) {
        if (!isAllowedColor(color)) {
            throw new IllegalArgumentException("Invalid color as keypeg: " + color);
        }
        this.color = ALLOWED_COLORS.stream()
            .filter(c -> c.getColorName().equals(color))
            .findFirst()
            .orElseThrow();
        setFigure(this.color.getFigure());
    }

    /**
     * @return the figure connected to this key peg
     */
    public String getFigure() {
        return figure;
    }

    /**
     * @param figure
     * private method to save the figure of this keypeg
     */
    private void setFigure(String figure) {
        this.figure = figure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KeyPeg keyPeg = (KeyPeg) o;
        return Objects.equals(color, keyPeg.color) && Objects.equals(figure, keyPeg.figure);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, figure);
    }

    @Override
    public String toString() {
        return "KeyPeg{color=" + color + ", figure='" + figure + "'}";
    }
}
