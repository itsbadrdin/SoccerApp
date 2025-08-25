
package soccer.event;

import soccer.Player;

public class Goal extends GameEvent {
    private Player scorer;

    public Goal(int minute, Player scorer) {
        super(minute, "Goal by " + scorer.getName());
        this.scorer = scorer;
        scorer.scoreGoal(); // increase player’s goals
    }

    public Player getScorer() {
        return scorer;
    }

    @Override
    public String toString() {
        return getMinute() + "': ⚽ GOAL by " + scorer.getName();
    }
}
