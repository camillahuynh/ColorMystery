package progark.mygdx.game.model.PegCombination;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import progark.mygdx.game.model.PegCombination.Peg.CodePeg;

public class PegCombination {
    private HashMap<Integer, PegInterface> combination;
    private int numPegs;

    /**
     * @param numPegs number of pegs the combination allows
     */
    public PegCombination(int numPegs) {
        this.numPegs = numPegs;
        this.combination = new HashMap<>();
    }

    /**
     * @return the hashmap that includes both peg and position of the peg
     */
    public HashMap<Integer, PegInterface> getCombination() {
        return new HashMap<>(combination);
    }

    /**
     * @return a list of the pegs in ordered manner (empty slots will be defined as
     *         null)
     */
    public ArrayList<PegInterface> getPegCombination() {
        ArrayList<PegInterface> list = new ArrayList<>();
        for (int i = 0; i < numPegs; i++) {
            list.add(combination.getOrDefault(i, null));
        }
        return list;
    }

    /**
     * @return a list of the pegs' color as string (empty slots will be defined as
     *         empty)
     */
    public ArrayList<String> getPegColorCombination() {
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < numPegs; i++) {
            PegInterface peg = combination.get(i);
            if (peg != null) {
                list.add(peg.getColor().getColorName());
            } else {
                list.add("empty");
            }
        }

        return list;
    }

    /**
     * @param peg
     * @return the position of a peg in the combination
     */
    public Integer getPegPosition(PegInterface peg) {
        if (peg == null)
            return null;

        for (Map.Entry<Integer, PegInterface> entry : combination.entrySet()) {
            if (entry.getValue().equals(peg)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /**
     * @param position in the combination
     * @return whether a position is a valid input considering the number of pegs
     *         the combination allows
     */
    private boolean isValidPosition(int position) {
        return position >= 0 && position < numPegs;
    }

    /**
     * @param position in the combination
     * @return whether a position already has a peg
     */
    private boolean isEmptyPosition(int position) {
        return isValidPosition(position) && !combination.containsKey(position);
    }

    /**
     * @param codepeg  to include in the combination
     * @param position of the codepeg inserted
     *
     *                 insertion of a codepeg in a certain position
     */
    public void setCodePeg(CodePeg codepeg, int position) {
        if (!isValidPosition(position)) {
            throw new IllegalArgumentException("Codepeg failed to insert due to invalid position");
        }
        combination.put(position, codepeg);
    }

    /**
     * @param position of a codepeg to delete
     *
     *                 deletes a codepeg of a given position
     */
    public void deleteCodePeg(int position) {
        if (!isValidPosition(position)) {
            throw new IllegalArgumentException("CodePeg failed to be deleted due to invalid position: " + position);
        }

        combination.remove(position);
    }

    public class Main {
        public static void main(String[] args) {
            // Create a PegCombination with 4 slots
            PegCombination pegCombination = new PegCombination(4);

            // Create some pegs
            CodePeg redPeg = new CodePeg("white");
            CodePeg bluePeg = new CodePeg("blue");
            CodePeg greenPeg = new CodePeg("green");

            // Add pegs at positions
            System.out.println("Adding pegs...");
            pegCombination.setCodePeg(redPeg, 0);
            pegCombination.setCodePeg(bluePeg, 1);
            pegCombination.setCodePeg(greenPeg, 2);

            // Print peg combination
            System.out.println("Peg combination: " + pegCombination.getPegColorCombination());

            // Try to replace a peg (should print warning if you add logging)
            System.out.println("Trying to replace peg at position 1...");
            pegCombination.setCodePeg(new CodePeg("yellow"), 1);

            // Print peg combination
            System.out.println("Peg combination: " + pegCombination.getPegColorCombination());

            // Get a peg's position
            System.out.println("Position of green peg: " + pegCombination.getPegPosition(greenPeg));

            // Test deletion
            System.out.println("Deleting peg at position 2...");
            pegCombination.deleteCodePeg(2);
            System.out.println("Peg combination after deletion: " + pegCombination.getPegColorCombination());

            // Test getting the HashMap copy
            System.out.println("Getting a copy of the combination map:");
            HashMap<Integer, PegInterface> copiedMap = pegCombination.getCombination();
            System.out.println(copiedMap);

            // Check if copying works (modifying copiedMap shouldn't affect original)
            copiedMap.put(3, new CodePeg("purple"));
            System.out.println("Modified copied map: " + copiedMap);
            System.out.println("Original combination should remain unchanged: " + pegCombination.getCombination());
        }
    }

}
