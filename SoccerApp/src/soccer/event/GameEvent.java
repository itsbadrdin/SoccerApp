package soccer.event;

public abstract class GameEvent {
    private int minute;
    private String description;

    public GameEvent(int minute, String description) {
        this.minute = minute;
        this.description = description;
    }

    public int getMinute() {
        return minute;
    }

    public String getDescription() {
        return description;
    }

    // Every event must have its own string format
    @Override
    public abstract String toString();
}

