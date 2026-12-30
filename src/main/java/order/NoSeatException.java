package order;

public class NoSeatException extends RuntimeException {
    public NoSeatException(String message) {
        super(message);
    }
}
