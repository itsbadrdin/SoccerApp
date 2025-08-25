package soccer.util;

import soccer.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerDatabase {
    private List<Player> players;

    public PlayerDatabase() {
        players = new ArrayList<>();
    }

    public void addPlayer(Player p) throws PlayerDatabaseException {
        if (p == null) {
            throw new PlayerDatabaseException("Cannot add a null player!");
        }
        if (players.contains(p)) {
            throw new PlayerDatabaseException("Player already exists: " + p.getName());
        }
        players.add(p);
    }

    public List<Player> getAllPlayers() {
        return players;
    }

    public Player findPlayerByName(String name) throws PlayerDatabaseException {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        throw new PlayerDatabaseException("Player not found: " + name);
    }
}

