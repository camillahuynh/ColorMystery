package progark.mygdx.game.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import progark.mygdx.game.model.PegCombination.Peg.PegInterface;
import progark.mygdx.game.model.PegCombination.Peg.CodePeg;
import progark.mygdx.game.model.PegCombination.Peg.KeyPeg;
import progark.mygdx.game.model.PegCombination.PegCombination;

public class CodeEvaluator {
    private final Game game;
    private final PegCombination secretCode;

    public CodeEvaluator(Game game){
        this.game = Objects.requireNonNull(game, "Game cannot be null");
        this.secretCode = this.game.getSecretCode();
    }

    public PegCombination evaluateCode(DecodingBoard decodingBoard){
        if (!game.getDecodingBoards().contains(decodingBoard)) {
            throw new IllegalArgumentException("Decoding board " + decodingBoard + " is not a part of this game.");
        }

        // Retrieve the secret key and the latest guess
        List<PegInterface> secretPegs = secretCode.getPegCombination();

        List<PegCombination> pastGuesses = decodingBoard.getCodePegs();
        if (pastGuesses.isEmpty()) {
            throw new IllegalStateException("No guesses found on the decoding board.");
        }

        PegCombination guess = pastGuesses.get(pastGuesses.size() - 1); // Get the last guess
        List<PegInterface> guessPegs = guess.getPegCombination();

        // Initialize key peg response
        PegCombination keyPegCombination = new PegCombination(game.getMode().getNumPegs());
        List<PegInterface> keyPegs = new ArrayList<>();

        // Track correct positions and remaining pegs
        boolean[] correctPositions = new boolean[secretPegs.size()];
        List<CodePeg> remainingSecretPegs = new ArrayList<>();
        List<CodePeg> remainingGuessPegs = new ArrayList<>();

        // First pass: Check for correct color & position (black key peg)
        for (int i = 0; i < secretPegs.size(); i++) {
            if (guessPegs.get(i).equals(secretPegs.get(i))) {
                keyPegs.add(new KeyPeg("black"));
                correctPositions[i] = true;
            } else {
                remainingSecretPegs.add((CodePeg) secretPegs.get(i));
                remainingGuessPegs.add((CodePeg) guessPegs.get(i));
            }
        }

        // Second pass: Check for correct color but wrong position (white key peg)
        for (CodePeg guessPeg : remainingGuessPegs) {
            if (remainingSecretPegs.contains(guessPeg)) {
                keyPegs.add(new KeyPeg("white"));
                remainingSecretPegs.remove(guessPeg); // Prevent duplicate matches
            }
        }

        // Fill remaining positions with empty pegs (if needed)
        while (keyPegs.size() < game.getMode().getNumPegs()) {
            keyPegs.add(new KeyPeg("empty"));
        }

        // Assign key pegs to keyPegCombination
        for (int i = 0; i < keyPegs.size(); i++) {
            keyPegCombination.setPegPosition((KeyPeg) keyPegs.get(i), i);
        }

        return keyPegCombination;
    }
}
