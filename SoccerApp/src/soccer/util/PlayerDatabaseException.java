package soccer.util;

// Custom exception class for player database errors
public class PlayerDatabaseException extends Exception {
    public PlayerDatabaseException(String message) {
        super(message);
    }
}
