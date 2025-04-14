package progark.mygdx.game.model.scoreboard;

import progark.mygdx.game.model.Player;

public class GeneralScoreboard extends Scoreboard {
    private static final String SCOREBOARD_FILE = "general_scoreboard.json";

    public GeneralScoreboard() {
        super();
        // Load previous scores from the file or database
        loadFromFile();
    }

    // Save the scoreboard to a persistent storage (file or database)
    public void saveToFile() {
        // Use Gson or another method to save the scoreboard to the SCOREBOARD_FILE
    }

    // Load the scoreboard from persistent storage
    public void loadFromFile() {
        // Use Gson or another method to load the data from the SCOREBOARD_FILE
    }

    // Add a player to the general scoreboard and save the data
    @Override
    public void addPlayer(Player player) {
        super.addPlayer(player);
        saveToFile();
    }
}
