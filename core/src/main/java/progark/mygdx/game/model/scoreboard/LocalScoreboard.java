package progark.mygdx.game.model.scoreboard;

import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;

public class LocalScoreboard extends Scoreboard {
    private Game currentGame;

    public LocalScoreboard(Game game) {
        super();
        this.currentGame = game;
    }

    // Add players from the current game to the local scoreboard
    public void updateWithCurrentGamePlayers() {
        for (Player player : currentGame.getPlayers()) {
            addPlayer(player);
        }
    }

    // Reset the scoreboard after each game session
    public void reset() {
        players.clear();
    }
}
