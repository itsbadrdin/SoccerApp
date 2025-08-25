package soccer;

import java.util.ArrayList;
import java.util.List;

public class Team implements Comparable<Team> {
    private String name;
    private List<Player> players;
    private int points;
    private int goalsScored;

    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.points = 0;
        this.goalsScored = 0;
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public String getName() {
        return name;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int p) {
        points += p;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public void addGoals(int g) {
        goalsScored += g;
    }

    @Override
    public int compareTo(Team other) {
        return Integer.compare(other.points, this.points);
    }

    @Override
    public String toString() {
        return name + " (Points: " + points + ", Goals: " + goalsScored + ")";
    }
}
