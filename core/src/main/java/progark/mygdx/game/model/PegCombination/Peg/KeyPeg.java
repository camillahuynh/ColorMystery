import java.util.List;

class KeyPeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        new Color("red"),
        new Color("black"));

    private Color color;
    private String figure;

    public KeyPeg(String color) {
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
            throw new IllegalArgumentException("Invalid color as keypeg: " + color);
        }
    }

    public String getFigure() {
        return figure;
    }

    private void setFigure(String figure) {
        this.figure = figure;
    }
}
