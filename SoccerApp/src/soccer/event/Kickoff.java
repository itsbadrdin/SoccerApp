package soccer.event;

public class Kickoff extends GameEvent {
    public Kickoff(int minute) {
        super(minute, "Kickoff");
    }

    @Override
    public String toString() {
        return getMinute() + "': 🔔 Kickoff";
    }
}
