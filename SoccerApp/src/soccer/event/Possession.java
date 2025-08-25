
package soccer.event;

public class Possession extends GameEvent {
    public Possession(int minute) {
        super(minute, "Ball possession change");
    }

    @Override
    public String toString() {
        return getMinute() + "': 🔄 Possession changed";
    }
}
