package progark.mygdx.game.model.PegCombination.Peg;


import java.util.List;
import java.util.Objects;

public class CodePeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        new Color("red"),
        new Color("blue"),
        new Color("green"),
        new Color("yellow"),
        new Color("orange"),
        new Color("purple"),
        new Color("pink"));

    private Color color;
    private String figure;

    public CodePeg(String color) {
        setColor(color);
    }

    /**
     * @param color
     *
     *          check whether a certain color is allowed for codepeg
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
     *          setting the color of a codepeg and updating the figure
     */
    public void setColor(String color) {
        if (isAllowedColor(color)) {
            this.color = new Color(color);
            setFigure(this.color.getFigure());
        } else {
            throw new IllegalArgumentException("Invalid color as codepeg: " + color);
        }
    }

    /**
     * @return the figure of the codepeg
     */
    public String getFigure() {
        return figure;
    }

    /**
     * @param figure
     *
     *          setting the figure of this codepeg
     */
    private void setFigure(String figure) {
        this.figure = figure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CodePeg codePeg = (CodePeg) o;
        return Objects.equals(color, codePeg.color) && Objects.equals(figure, codePeg.figure);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, figure);
    }

    @Override
    public String toString() {
        return "CodePeg{color=" + color + ", figure='" + figure + "'}";
    }
}
