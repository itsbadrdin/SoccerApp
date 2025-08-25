package soccer.play;

public class DisplayString implements IDisplayDataItem {
    private int id;
    private String value;
    private String type;

    public DisplayString(int id, String value, String type) {
        this.id = id;
        this.value = value;
        this.type = type;
    }

    @Override
    public boolean isDetailAvailable() {
        return value != null && !value.isEmpty();
    }

    @Override
    public String getDisplayDetail() {
        return value;
    }

    @Override
    public int getID() {
        return id;
    }

    @Override
    public String getDetailType() {
        return type;
    }

    @Override
    public String toString() {
        return type + " [" + id + "]: " + value;
    }
}
