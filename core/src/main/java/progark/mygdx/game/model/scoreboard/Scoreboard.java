package progark.mygdx.game.model.scoreboard;
import java.util.*;

import progark.mygdx.game.model.Player;

public class Scoreboard {
    protected List<Player> players;

    public Scoreboard() {
        players = new ArrayList<>();
    }

    // Add a player and their score to the scoreboard
    public void addPlayer(Player player) {
        players.add(player);
    }

    // Sort players based on their scores (e.g., by highest score first)
    public void sortPlayersByScore() {
        players.sort(Comparator.comparingInt(p -> -p.getScore().getScoreNum()));
    }

    // Get a list of player names sorted by score
    public List<String> getSortedPlayerNames() {
        List<String> sortedNames = new ArrayList<>();
        sortPlayersByScore();
        for (Player player : players) {
            sortedNames.add(player.getName());
        }
        return sortedNames;
    }

    // Get all players in the scoreboard
    public List<Player> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return "Scoreboard{" +
            "players=" + players +
            '}';
    }
}
