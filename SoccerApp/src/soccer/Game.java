package soccer;

import soccer.event.GameEvent;
import soccer.event.Goal;
import soccer.event.Kickoff;
import soccer.event.Possession;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    private Team homeTeam;
    private Team awayTeam;
    private List<GameEvent> events;
    private int homeGoals;
    private int awayGoals;

    public Game(Team home, Team away) {
        this.homeTeam = home;
        this.awayTeam = away;
        this.events = new ArrayList<>();
        this.homeGoals = 0;
        this.awayGoals = 0;
    }

    public void playGame() {
        Random rand = new Random();
        events.add(new Kickoff(0));

        int numberOfEvents = rand.nextInt(6) + 3; // 3–8 events
        for (int i = 0; i < numberOfEvents; i++) {
            int minute = rand.nextInt(90) + 1;
            int eventType = rand.nextInt(3);

            switch (eventType) {
                case 0 -> events.add(new Possession(minute));
                case 1 -> {
                    Player scorer = new Player("Player " + (i + 1));
                    events.add(new Goal(minute, scorer));
                    if (rand.nextBoolean()) {
                        homeGoals++;
                        homeTeam.addGoals(1);
                    } else {
                        awayGoals++;
                        awayTeam.addGoals(1);
                    }
                }
                case 2 -> events.add(new Kickoff(minute));
            }
        }

        // assign points
        if (homeGoals > awayGoals) {
            homeTeam.addPoints(3);
        } else if (awayGoals > homeGoals) {
            awayTeam.addPoints(3);
        } else {
            homeTeam.addPoints(1);
            awayTeam.addPoints(1);
        }
    }

    public String getResult() {
        return homeTeam.getName() + " " + homeGoals + " - " + awayGoals + " " + awayTeam.getName();
    }
}
