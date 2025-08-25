package soccer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class League {
    private String name;
    private List<Team> teams;
    private List<Game> games;

    public League(String name) {
        this.name = name;
        this.teams = new ArrayList<>();
        this.games = new ArrayList<>();
    }

    public void addTeam(Team t) {
        teams.add(t);
    }

    public void scheduleGames() {
        for (int i = 0; i < teams.size(); i++) {
            for (int j = i + 1; j < teams.size(); j++) {
                games.add(new Game(teams.get(i), teams.get(j)));
            }
        }
    }

    public void playAllGames() {
        for (Game g : games) {
            g.playGame();
            System.out.println(g.getResult());
        }
    }

    public void showTable() {
        Collections.sort(teams);
        System.out.println("\n--- League Table: " + name + " ---");
        for (Team t : teams) {
            System.out.println(t);
        }
    }
}
