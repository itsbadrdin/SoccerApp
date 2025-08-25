package soccer.play;

public interface IDisplayDataItem {

    // whether this item has more detail to show
    boolean isDetailAvailable();

    // what detail to show
    String getDisplayDetail();

    // every item has an ID (optional)
    int getID();

    // type of detail (example: "Team", "Game", "Player")
    String getDetailType();
}
