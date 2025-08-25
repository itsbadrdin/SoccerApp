package soccer;

import soccer.event.GameEvent;
import soccer.event.Goal;
import soccer.event.Kickoff;
import soccer.event.Possession;
import soccer.play.DisplayString;
import soccer.util.PlayerDatabase;
import soccer.util.PlayerDatabaseException;

public class Main {
    public static void main(String[] args) {
        try {
            // --- Setup Player Database ---
            PlayerDatabase db = new PlayerDatabase();
            db.addPlayer(new Player("Alice"));
            db.addPlayer(new Player("Bob"));
            db.addPlayer(new Player("Charlie"));
            db.addPlayer(new Player("Diana"));
            db.addPlayer(new Player("Ethan"));
            db.addPlayer(new Player("Fiona"));

            // --- Setup Teams ---
            Team robins = new Team("The Robins");
            robins.addPlayer(db.findPlayerByName("Alice"));
            robins.addPlayer(db.findPlayerByName("Bob"));

            Team owls = new Team("The Owls");
            owls.addPlayer(db.findPlayerByName("Charlie"));
            owls.addPlayer(db.findPlayerByName("Diana"));

            Team hens = new Team("The Hens");
            hens.addPlayer(db.findPlayerByName("Ethan"));
            hens.addPlayer(db.findPlayerByName("Fiona"));

            // --- Setup League ---
            League league = new League("Champions League");
            league.addTeam(robins);
            league.addTeam(owls);
            league.addTeam(hens);

            league.scheduleGames();

            // --- Play All Games ---
            league.playAllGames();

            // --- Show Final Table ---
            league.showTable();

            // --- Example of DisplayString ---
            DisplayString ds = new DisplayString(1, "League Completed", "Info");
            System.out.println("\n" + ds);

        } catch (PlayerDatabaseException e) {
            System.out.println("⚠ Player database error: " + e.getMessage());
        }
    }
}
