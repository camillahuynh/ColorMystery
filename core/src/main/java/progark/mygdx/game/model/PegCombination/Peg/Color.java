package progark.mygdx.game.model.PegCombination.Peg;

import java.util.Map;
import java.util.Objects;

public class Color {
    private static final Map<String, String> COLOR_TO_FIGURE = Map.of(
        "red", "circle",
        "white", "diamond",
        "blue", "square",
        "green", "triangle",
        "yellow", "star",
        "orange", "hexagon",
        "purple", "pentagon",
        "black", "cross",
        "pink", "heart");


    private final String colorName;
    private final String figure;

    public Color(String colorName) {
        if (!COLOR_TO_FIGURE.containsKey(colorName)) {
            throw new IllegalArgumentException("Invalid color: " + colorName);
        }
        this.colorName = colorName;
        this.figure = COLOR_TO_FIGURE.get(colorName);
    }

    /**
     * @return color name as string
     */
    public String getColorName() {
        return this.colorName;
    }

    public String getFigure() {
        return this.figure;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Color color = (Color) obj;
        return Objects.equals(colorName, color.colorName); // Compare by name only
    }

    @Override
    public int hashCode() {
        return Objects.hash(colorName);
    }

    @Override
    public String toString() {
        return "Color{name='" + colorName + "', figure='" + figure + "'}";
    }
}
