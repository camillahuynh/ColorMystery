import java.util.List;

class CodePeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        new Color("white"),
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

    public boolean isAllowedColor(String color) {
        Color checkedColor = new Color(color);
        if (!ALLOWED_COLORS.contains(checkedColor)) {
            return false;
        }
        return true;
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(String color) {
        if (isAllowedColor(color)) {
            this.color = new Color(color);
            setFigure(this.color.getFigure());
        } else {
            throw new IllegalArgumentException("Invalid color as codepeg: " + color);
        }
    }

    public String getFigure() {
        return figure;
    }

    private void setFigure(String figure) {
        this.figure = figure;
    }
}
