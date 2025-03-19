package progark.mygdx.game.model.PegCombination;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import progark.mygdx.game.model.PegCombination.Peg.CodePeg;
import progark.mygdx.game.model.PegCombination.Peg.PegInterface;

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
}
