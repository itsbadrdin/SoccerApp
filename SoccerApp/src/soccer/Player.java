package soccer;

public class Player implements Comparable<Player> {
    private String name;
    private int goals;

    public Player(String name) {
        this.name = name;
        this.goals = 0;
    }

    public String getName() {
        return name;
    }

    public int getGoals() {
        return goals;
    }

    public void scoreGoal() {
        goals++;
    }

    @Override
    public int compareTo(Player other) {
        return Integer.compare(other.goals, this.goals); // higher goals rank first
    }

    @Override
    public String toString() {
        return name + " (Goals: " + goals + ")";
    }
}
