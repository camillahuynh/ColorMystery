package progark.mygdx.game.model.PegCombination.Peg;

class CodePeg implements PegInterface {
    private String color;
    private int position;
    private String figure;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getFigure() {
        return figure;
    }

    public void setFigure(String figure) {
        this.figure = figure;
    }
}
