package progark.mygdx.game.model.PegCombination.Peg;

import java.util.List;
import java.util.Objects;

public class KeyPeg implements PegInterface {
    private static final List<Color> ALLOWED_COLORS = List.of(
        Color.of("white"),
        Color.of("black"));

    private Color color;

    public KeyPeg(String color) {
        setColor(color);
    }

    public boolean isAllowedColor(String color) {
        try {
            return ALLOWED_COLORS.contains(Color.of(color));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(String color) {
        if (!isAllowedColor(color)) {
            throw new IllegalArgumentException("Invalid color as code peg: " + color);
        }
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KeyPeg keyPeg = (KeyPeg) o;
        return Objects.equals(color, keyPeg.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color);
    }

    @Override
    public String toString() {
        return "KeyPeg{color=" + color + "'}";
    }
}
