import java.util.Map;
import java.util.Objects;

public class Color {
    private static final Map<String, Map<String, String>> COLOR_TO_ATTRIBUTES = Map.of(
        "red", Map.of("figure", "circle", "rgb", "#FF0000"),
        "white", Map.of("figure", "diamond", "rgb", "#FFFFFF"),
        "blue", Map.of("figure", "square", "rgb", "#0000FF"),
        "green", Map.of("figure", "triangle", "rgb", "#008000"),
        "yellow", Map.of("figure", "star", "rgb", "#FFFF00"),
        "orange", Map.of("figure", "hexagon", "rgb", "#FFA500"),
        "purple", Map.of("figure", "pentagon", "rgb", "#800080"),
        "black", Map.of("figure", "cross", "rgb", "#000000"),
        "pink", Map.of("figure", "heart", "rgb", "#FFC0CB"));

    private final String colorName;
    private final String rgbCode;
    private final String figure;

    public Color(String colorName) {
        if (!COLOR_TO_ATTRIBUTES.containsKey(colorName)) {
            throw new IllegalArgumentException("Invalid color: " + colorName);
        }
        this.colorName = colorName;
        this.rgbCode = COLOR_TO_ATTRIBUTES.get(colorName).get("rgb");
        this.figure = COLOR_TO_ATTRIBUTES.get(colorName).get("figure");
    }

    /**
     * @return color name as string
     */
    public String getColorName() {
        return this.colorName;
    }

    public String getRgbCode() {
        return this.rgbCode;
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
        return "Color{name='" + colorName + "', figure='" + figure + "', rgb='" + rgbCode + "'}";
    }
}
