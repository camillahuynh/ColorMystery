package progark.mygdx.game.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import progark.mygdx.game.model.PegCombination.Peg.CodePeg;
import progark.mygdx.game.model.PegCombination.PegCombination;

public class CodeGenerator {
    private final Game game;
    private static final List<String> VALID_COLORS = Collections.unmodifiableList(
        Arrays.asList(new String[] {
            "red",
            "blue",
            "green",
            "yellow",
            "orange",
            "purple",
            "pink"}));
    private static final Random rand = new Random();

    public CodeGenerator(Game game) {
        this.game = Objects.requireNonNull(game, "Game cannot be null");
    }

    /**
     * @return game which this code generator generates code for
     */
    public Game getGame(){
        return game;
    }

    /**
     * @return peg combination for secret code
     */
    public PegCombination generateCode() {
        int numColors = game.getMode().getNumColors();
        int numPegs = game.getMode().getNumPegs();

        List<String> gameColors = selectGameColors(numColors);
        List<String> secretCodeColors = generateSecretColors(gameColors, numPegs);

        PegCombination pegCombination = new PegCombination(numPegs);
        for (int i = 0; i < numPegs; i++) {
            pegCombination.setPegPosition(new CodePeg(secretCodeColors.get(i)), i);
        }
        return pegCombination;
    }

    /**
     * @return list of colors as string possible to choose as code peg in the game
     */
    private List<String> selectGameColors(int numColors) {
        List<String> availableColors = new ArrayList<>(VALID_COLORS);
        Collections.shuffle(availableColors, rand);
        return availableColors.subList(0, numColors);
    }

    /**
     * @return list of color for each peg in the secret code (may contain multiple of the same color)
     */
    private List<String> generateSecretColors(List<String> gameColors, int numPegs) {
        List<String> secretCodeColors = new ArrayList<>();
        for (int i = 0; i < numPegs; i++) {
            secretCodeColors.add(gameColors.get(rand.nextInt(gameColors.size())));
        }
        return secretCodeColors;
    }

    @Override
    public String toString() {
        return "CodeGenerator{game=" + game.getMode().getClass().getSimpleName() + "}";
    }
}
